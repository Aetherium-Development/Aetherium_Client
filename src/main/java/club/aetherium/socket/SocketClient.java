package club.aetherium.socket;

import club.aetherium.api.util.impl.general.CipherUtil;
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
import java.util.HashMap;
import java.util.Map;

public class SocketClient {

    private Socket socket;
    private ObjectInputStream inputStream;
    private ObjectOutputStream outputStream;

    private boolean loggedIn = false;
    private String username;

    private PublicKey outPublicKey;
    private PrivateKey inPrivateKey;
    private boolean encrypted = false;

    private Map<String, String> userCapeList = new HashMap<>();
    private long lastRefresh = 0;

    public void connect() throws Exception {
        socket = new Socket("127.0.0.1", 2382);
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
                        this.sendPacket(new LoginPacket("thepython", CipherUtil.encrypt("hello", outPublicKey)));
                    }

                    else if(packet instanceof LoginResultPacket) {
                        if(((LoginResultPacket) packet).isSuccess()) {
                            this.loggedIn = true;
                            this.sendPacket(new UpdateInfoPacket(Minecraft.getMinecraft().getSession().getUsername()));
                            this.updateUserInfo();
                        }
                        System.out.println("Login Success: " + ((LoginResultPacket) packet).isSuccess());
                    }

                    else if(packet instanceof UserInfoPacket) {
                        if(userCapeList.containsKey(((UserInfoPacket) packet).getMcUsername())) {
                            userCapeList.replace(((UserInfoPacket) packet).getMcUsername(), ((UserInfoPacket) packet).getEquippedCape());
                        }
                        else{
                            userCapeList.put(((UserInfoPacket) packet).getMcUsername(), ((UserInfoPacket) packet).getEquippedCape());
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
                    if((System.currentTimeMillis() - lastRefresh) > 15000) {
                        try {
                            if(Minecraft.getMinecraft().theWorld != null) {
                                if(Minecraft.getMinecraft().theWorld.playerEntities.size() >= 1) {
                                    for(EntityPlayer player : Minecraft.getMinecraft().theWorld.playerEntities) {
                                        sendPacket(new club.aetherium.socket.packet.impl.clienttoserver.UserInfoPacket(player.getGameProfile().getName()));
                                    }
                                }
                            }
                        }
                        catch(Exception e){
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
}
