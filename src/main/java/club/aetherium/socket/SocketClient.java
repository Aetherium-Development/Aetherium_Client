package club.aetherium.socket;

import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.util.impl.general.CipherUtil;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.MainMenu;
import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;
import club.aetherium.socket.packet.impl.clienttoserver.LoginPacket;
import club.aetherium.socket.packet.impl.clienttoserver.UpdateInfoPacket;
import club.aetherium.socket.packet.impl.servertoclient.LoginResultPacket;
import club.aetherium.socket.packet.impl.servertoclient.PublicKeyPacket;
import club.aetherium.socket.packet.impl.servertoclient.UserInfoPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.security.*;
import java.util.*;

public class SocketClient {

    private Socket socket;
    private ObjectInputStream inputStream;
    private ObjectOutputStream outputStream;

    private boolean loggedIn = false;
    private String username;
    private boolean plus;
    private boolean bunnyEars;

    private PublicKey outPublicKey;
    private PrivateKey inPrivateKey;
    private boolean encrypted = false;

    // Maps/Lists of users and their capes
    private List<String> userList = new ArrayList<>();
    private Map<String, String> userCapeList = new HashMap<>();
    private Map<String, String> userBandanaList = new HashMap<>();
    private List<String> userBunnyEarsList = new ArrayList<>();
    private Map<String, Integer> userRankList = new HashMap<>();
    private List<String> userPlusList = new ArrayList<>();

    // List of capes/bandanas we own
    private List<String> selfCapeList = new ArrayList<>();
    private List<String> selfBandanaList = new ArrayList<>();

    // Equipped cape
    private String equippedCape = "";
    // Equipped Bandana
    private String equippedBandana = "";
    // Equipped Bunny ears
    private boolean equippedBunnyEars = false;

    private long lastRefresh = 0;

    public void connect() throws Exception {
        socket = new Socket("165.1.71.152", 2382);
        inputStream = new ObjectInputStream(socket.getInputStream());
        outputStream = new ObjectOutputStream(socket.getOutputStream());
        listen();
        exchange();
    }

    public void listen() {
        Thread listenThread = new Thread(() -> {
            while(socket.isConnected()) {
                try {
                    Object packet = inputStream.readObject();

                    if(packet instanceof PublicKeyPacket) {
                        this.outPublicKey = ((PublicKeyPacket) packet).getPublicKey();
                        this.encrypted = true;
                    }

                    else if(packet instanceof LoginResultPacket) {
                        if(((LoginResultPacket) packet).isSuccess()) {
                            this.loggedIn = true;
                            this.sendPacket(new UpdateInfoPacket(Minecraft.getMinecraft().getSession().getUsername()));
                            this.updateUserInfo();
                            Minecraft.getMinecraft().displayGuiScreen(new MainMenu());
                        }

                        if(((LoginResultPacket) packet).isSuccess()) {
                            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Successfully logged in!", "Welcome back"));
                        } else {
                            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.ERROR, "Failed to log in!", "Did you make a typo?"));
                        }
                    }

                    else if(packet instanceof UserInfoPacket) {
                        UserInfoPacket userInfoPacket = (UserInfoPacket) packet;
                        if(userCapeList.containsKey(userInfoPacket.getMcUsername())) {
                            userCapeList.replace(userInfoPacket.getMcUsername(), userInfoPacket.getEquippedCape());
                        }
                        else{
                            userCapeList.put(userInfoPacket.getMcUsername(), userInfoPacket.getEquippedCape());
                        }
                        if(!userList.contains(userInfoPacket.getMcUsername())) {
                            userList.add(userInfoPacket.getMcUsername());
                        }
                        if(userBandanaList.containsKey(userInfoPacket.getMcUsername())) {
                            userBandanaList.replace(userInfoPacket.getMcUsername(), userInfoPacket.getEquippedBandana());
                        }
                        else{
                            userBandanaList.put(userInfoPacket.getMcUsername(), userInfoPacket.getEquippedBandana());
                        }
                        if(userInfoPacket.isEquippedBunnyEars()) {
                            if(!userBunnyEarsList.contains(userInfoPacket.getMcUsername())) {
                                userBunnyEarsList.add(userInfoPacket.getMcUsername());
                            }
                        }
                        else {
                            userBunnyEarsList.remove(userInfoPacket.getMcUsername());
                        }
                        if(userInfoPacket.isPlus()) {
                            if(!userPlusList.contains(userInfoPacket.getMcUsername())) {
                                userPlusList.add(userInfoPacket.getMcUsername());
                            }
                        }
                        else {
                            userPlusList.remove(userInfoPacket.getMcUsername());
                        }
                        if(userRankList.containsKey(userInfoPacket.getMcUsername())) {
                            userRankList.replace(userInfoPacket.getMcUsername(), userInfoPacket.getRank());
                        }
                        else{
                            userRankList.put(userInfoPacket.getMcUsername(), userInfoPacket.getRank());
                        }
                        if(userInfoPacket.getMcUsername().equals(Minecraft.getMinecraft().getSession().getProfile().getName())) {
                            selfCapeList.clear();
                            selfBandanaList.clear();
                            selfCapeList.addAll(Arrays.asList(userInfoPacket.getCapes()));
                            selfBandanaList.addAll(Arrays.asList(userInfoPacket.getBandanas()));
                            this.plus = userInfoPacket.isPlus();
                            this.bunnyEars = userInfoPacket.isBunnyEars();
                            this.equippedCape = userInfoPacket.getEquippedCape();
                            this.equippedBandana = userInfoPacket.getEquippedBandana();
                            this.equippedBunnyEars = userInfoPacket.isEquippedBunnyEars();
                        }
                    }

                }
                catch(Exception e) {
                    e.printStackTrace();
                }
            }
        });
        listenThread.start();
    }

    public void updateUserInfo() {
        Thread userInfoThread = new Thread(() -> {
            while(true) {
                // refresh every 10 sec
                    if((System.currentTimeMillis() - lastRefresh) > 10000) {
                        Logger.info("Refreshing user information!");
                        try {
                            if(Minecraft.getMinecraft().theWorld != null) {
                                if(!Minecraft.getMinecraft().theWorld.playerEntities.isEmpty()) {
                                    for(EntityPlayer player : Minecraft.getMinecraft().theWorld.playerEntities) {
                                        sendPacket(new club.aetherium.socket.packet.impl.clienttoserver.UserInfoPacket(player.getGameProfile().getName()));
                                    }
                                }
                            }
                        } catch(Exception e){
                            e.printStackTrace();
                        }

                        lastRefresh = System.currentTimeMillis();
                    }
                }
        });
        userInfoThread.start();
    }

    public void sendPacket(AetheriumPacket packet) {
        if(packet.getDirection() == PacketDirection.CLIENT_TO_SERVER) {
            try {
                outputStream.writeObject(packet);
                outputStream.flush();
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isBunnyEars() {
        return bunnyEars;
    }

    public void exchange() throws NoSuchAlgorithmException {
        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(2048);
        KeyPair pair = gen.generateKeyPair();
        this.inPrivateKey = pair.getPrivate();
        this.sendPacket(new club.aetherium.socket.packet.impl.clienttoserver.PublicKeyPacket(pair.getPublic()));
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public PublicKey getOutPublicKey() {
        return outPublicKey;
    }

    public Map<String, String> getUserCapeList() {
        return userCapeList;
    }

    public Map<String, String> getUserBandanaList() {
        return userBandanaList;
    }

    public List<String> getUserBunnyEarsList() {
        return userBunnyEarsList;
    }

    public Map<String, Integer> getUserRankList() {
        return userRankList;
    }

    public List<String> getUserPlusList() {
        return userPlusList;
    }

    public List<String> getSelfBandanaList() {
        return selfBandanaList;
    }

    public List<String> getSelfCapeList() {
        return selfCapeList;
    }

    public String getEquippedCape() {
        return equippedCape;
    }

    public String getEquippedBandana() {
        return equippedBandana;
    }

    public boolean isEquippedBunnyEars() {
        return equippedBunnyEars;
    }

}
