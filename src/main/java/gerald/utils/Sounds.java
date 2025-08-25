package gerald.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.Timer;

import gerald.model.Constants;
import gerald.model.states.GameState;

public class Sounds {
    private static Sound sound;
    private static Sound lightningSound;
    private static Sound fireSound;
    private static Sound pickUpSound;

    // music
    private static Music music;
    private static Music levelMusic;
    private static Music gameOverMusic;
    private static Music bossMusic;
    private static Music victoryMusic;
    private static Music menuMusic;
    private static Music settingsMusic;
    private static Music loreMusic;
    private static Music bookGoneMusic;

    // used to swap between monster death sounds
    private static int monsterDieSound = 0;
    private static Timer walkingSoundTimer;
    private static int walkingSound = 0;
    private static int HurtSound = 0;

    static {
        lightningSound = Gdx.audio.newSound(Gdx.files.internal("sounds/lightningSpell/lightning.mp3"));
        fireSound = Gdx.audio.newSound(Gdx.files.internal("sounds/fireSpell/foom_0.mp3"));
        pickUpSound = Gdx.audio.newSound(Gdx.files.internal("sounds/pickUp/rise.mp3"));
        levelMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/levels/cave1.ogg"));
        gameOverMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/gameOver/defeat.mp3"));     
        bossMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/boss/boss.mp3"));     
        victoryMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/victory/victory.mp3"));     
        menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/menu/menu.mp3"));   
        settingsMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/settings/awesomeness.wav"));
        loreMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/lore/beforeStolenBook/Of Far Different Nature - Scene - Epic Departure (CC-BY).mp3"));
        bookGoneMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/music/lore/afterStolenBook/Watcher (1).mp3"));
    }

    public static Timer getWalkingTimer(){
        return walkingSoundTimer;
    }

    public static void setWalkingTimer(){
        walkingSoundTimer = null;
    }

    public static void initiateWalkingTimer(){
        walkingSoundTimer = new Timer();
    }

    public static void clearWalkingTimer(){
        walkingSoundTimer.clear();
    }

    public static void stopWalkingTimer() {
        walkingSoundTimer.stop();
    }

    public static void setWalkingTimer(Timer timer){
        walkingSoundTimer = timer;
    }

    public static void monsterDieSound() {

        if (sound == null) {
            sound = Gdx.audio.newSound(Gdx.files.internal("sounds/monsterDead/1.mp3"));
        }

        monsterDieSound += 1;

        switch (monsterDieSound) {
            case (0):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/monsterDead/1.mp3"));
                sound.play(0.1f);
                break;
            case (1):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/monsterDead/2.mp3"));
                sound.play(0.1f);
                break;
            case (2):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/monsterDead/3.mp3"));
                sound.play(0.1f);
                monsterDieSound = -1;
                break;
        }
    };

    public static void startWalking() {
        walkingSoundTimer.scheduleTask(new Timer.Task() {
            @Override
            public void run() {
                startWalkingSound();
            }
        }, 0, 1);
    }

    private static void startWalkingSound() {

        if (sound == null) {
            sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/1.mp3"));
        }

        switch (walkingSound) {
            case 0:
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/1.mp3"));
                sound.play(0.02f);
                break;
            case 1:
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/2.mp3"));
                sound.play(0.02f);
                break;
            case 2:
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/3.mp3"));
                sound.play(0.02f);
                break;
            case 3:
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/4.mp3"));
                sound.play(0.02f);
                break;
            case 4:
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/walking/5.mp3"));
                sound.play(0.02f);
                break;
        }

        if (walkingSound == 4) {
            walkingSound = 0;
        } else {
            walkingSound += 1;
        }
    }

    public static void playSpellSound(int spellType){
        if (spellType == Constants.FIRE_SPELL) {
            playFireSpellSound();
        }
        else {
            sound = lightningSound;
            sound.play(0.03f);
        }
        
    }

    public static void pickUpSound() {
        sound = pickUpSound;
        sound.play(0.1f);
    }

    public static void playFireSpellSound() {
        sound = fireSound;
        sound.play(0.03f);
    }

    public static void hurtSound() {

        if (sound == null) {
            sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/1.mp3"));
        }

        if (walkingSoundTimer == null) {
            walkingSoundTimer = new Timer();
        }

        HurtSound += 1;

        switch (HurtSound) {
            case (0):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/1.mp3"));
                sound.play(0.1f);
                break;
            case (1):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/2.mp3"));
                sound.play(0.1f);
                break;
            case (2):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/3.mp3"));
                sound.play(0.1f);
                break;
            case (3):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/4.mp3"));
                sound.play(0.1f);
                break;
            case (4):
                sound = Gdx.audio.newSound(Gdx.files.internal("sounds/hurt/5.mp3"));
                sound.play(0.1f);
                HurtSound = -1;
                break;

        }
    };

    public int getWalkIteration(){
        return walkingSound;
    }

    public int getHurtIteration(){
        return HurtSound;
    }

    public int getMonsterDieIteration(){
        return monsterDieSound;
    }

    public static void playMusic(GameState state) {
        if (state == GameState.GAME_OVER) {
            music = gameOverMusic;
        }
        else if (state == GameState.LVLFinal_BOSS) {
            music = bossMusic;  
        }
        else if (state == GameState.LVLFinal_VICTORY) {
            music = victoryMusic;
        }
        else if (state == GameState.MENU) {
            music = menuMusic;
        }
        else if (state == GameState.SETTINGS) {
            music = settingsMusic;
        }
        else if (state == GameState.LORE) {
            music = loreMusic;
        }
        else if (state == GameState.BOOK_GONE_LORE) {
            music = bookGoneMusic;
        }
        else {
            music = levelMusic;
        }
        
        music.setLooping(true);
        music.setVolume(0.06f);
        music.play();
    }
    
    public static void stopMusic() {
        music.stop();
    }

    /**
     * Stops the music, then starts it anew. Used if the GameState, and thus the
     * music, changes, while the map is the same
     * 
     * @param test boolean representing wether it is used in a test
     */
    public static void stopPlayMusic(boolean test) {
        if (!test) {
            stopMusic();
            playMusic(GameState.state);
        }
    }

}
