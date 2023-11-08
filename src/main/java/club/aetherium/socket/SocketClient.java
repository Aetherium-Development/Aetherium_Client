package club.aetherium.socket;

import club.aetherium.api.util.impl.general.CipherUtil;
import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;
import club.aetherium.socket.packet.impl.clientbound.LoginPacket;
import club.aetherium.socket.packet.impl.serverbound.LoginResultPacket;
import club.aetherium.socket.packet.impl.serverbound.PublicKeyPacket;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.security.*;

public class SocketClient {

    private Socket socket;
    private ObjectInputStream inputStream;
    private ObjectOutputStream outputStream;

    private boolean loggedIn = false;
    private String username;

    private PublicKey outPublicKey;
    private PrivateKey inPrivateKey;
    private boolean encrypted = false;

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
                    }

                    else if(packet instanceof LoginResultPacket) {
                        if(((LoginResultPacket) packet).isSuccess()) {
                            this.loggedIn = true;
                        }
                        System.out.println("Login Success: " + ((LoginResultPacket) packet).isSuccess());
                    }

                }
                catch(Exception e) {
                    e.printStackTrace();
                }
            }
        });
        listenThread.start();
    }

    public void sendPacket(AetheriumPacket packet) {
        if(packet.getDirection() == PacketDirection.CLIENTBOUND) {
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
        this.sendPacket(new club.aetherium.socket.packet.impl.clientbound.PublicKeyPacket(pair.getPublic()));
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public PublicKey getOutPublicKey() {
        return outPublicKey;
    }

}
