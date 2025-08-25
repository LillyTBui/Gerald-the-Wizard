package gerald.model;

import gerald.controller.KeyboardState;

public final class Constants {
    public final static float PPM = 36; // pixel per meter
    public final static int GAME_WIDTH = 600;
    public final static int GAME_HEIGHT = 600;

    public static KeyboardState keyboardSettings = KeyboardState.RIGHT;

    public static float typingDelay = 0.05f;
    public static int currentPlayerHP = 100;
    
    public static final int bossMaxHP = 1100;
    public static final int playerMaxHP = 100;
    public static final int enemyMaxHP = 100;
    
    // Filters
    // box2d uses bitwise operations on filters to determine if they collide
    public final static short BIT_WALL = 1;
    public final static short BIT_PLAYER = 2;
    public final static short BIT_SPELL = 4;
    public final static short BIT_ENEMY = 8;
    public final static short BIT_WAND_OR_BOOK = 16;
    public final static short BIT_OBJECT = 32;
    public final static short BIT_DOOR = 64;
    public final static short BIT_POTION = 128;
    public final static short BIT_BOOK = 256;

    public final static int LIGHTNING_SPELL = 0;
    public final static int FIRE_SPELL = 1;

}

