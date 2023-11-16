package dev.tr7zw.entityculling;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Config {

    public int configVersion = 4;
    public  static boolean renderNametagsThroughWalls = true;
    public  static Set<String> blockEntityWhitelist = new HashSet<>(Arrays.asList("tile.beacon"));
    public static int tracingDistance = 128;
    public  static boolean debugMode = false;
    public  static int sleepDelay = 10;
    public  static int hitboxLimit = 50;
    public  static boolean skipMarkerArmorStands = true;
    
}
