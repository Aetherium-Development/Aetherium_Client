package club.aetherium.socket.packet.impl.servertoclient;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UserInfoPacket extends AetheriumPacket {

    private String mcUsername;
    private String[] capes;
    private String equippedCape;
    private String[] bandanas;
    private String equippedBandana;
    private boolean bunnyEars;
    private boolean equippedBunnyEars;
    private int rank;
    private boolean plus;

    public UserInfoPacket(String mcUsername, String[] capes, String equippedCape, String[] bandanas, String equippedBandana, boolean bunnyEars, boolean equippedBunnyEars, int rank, boolean plus) {
        super(PacketDirection.SERVER_TO_CLIENT);
        this.mcUsername = mcUsername;
        this.capes = capes;
        this.equippedCape = equippedCape;
        this.bandanas = bandanas;
        this.equippedBandana = equippedBandana;
        this.bunnyEars = bunnyEars;
        this.equippedBunnyEars = equippedBunnyEars;
        this.rank = rank;
        this.plus = plus;
    }

    public String getMcUsername() {
        return mcUsername;
    }

    public String[] getCapes() {
        return capes;
    }

    public String getEquippedCape() {
        return equippedCape;
    }

    public String[] getBandanas() {
        return bandanas;
    }

    public String getEquippedBandana() {
        return equippedBandana;
    }

    public int getRank() {
        return rank;
    }

    public boolean isBunnyEars() {
        return bunnyEars;
    }

    public boolean isEquippedBunnyEars() {
        return equippedBunnyEars;
    }

    public boolean isPlus() {
        return plus;
    }
}
