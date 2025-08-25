package gerald.utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.scenes.scene2d.ui.List;

import gerald.controller.KeyboardState;
import gerald.model.Constants;

/**
 * Contains all the messages that will be displayed to the player and keeps
 * track of which messages has been displayed by putting them in a HashSet.
 * <p>
 * <strong>You must end all messages with a space.</strong>
 * </p>
 * 
 */
public class Messages {
    // BEGINNING/LORE HERE
    // The messages of the story before the game stars. The purpose. The goal.
    public final static String LORE_1 = "A long, long time ago in the kingdom of Matricaria, The Wizard Gerald lived in one of the King's castles. He was entrusted with all medicinal and magical affairs in the kingdom.        He offered help to whoever needed it."; 
    public final static String LORE_2 = "One day, Gerald was about to make one of his mixtures from an ancient book in his collection, 'the Book of Tearum Foliarum Saculum'.";
    public final static String LORE_3 = "However, he found that the book had been taken! Enemies had begun to infiltrate the castle. He needs to find the book tonight; the book contains certain formulas the enemies might use for evil! What should Gerald do? Can you help Gerald find the book? ";
    public final static String LORE = LORE_1 + "\n" + LORE_2 + "\n" + LORE_3;

    // POP-UP MESSAGES
    // Here we have the messages given to the player during the game
    public final static String MOVE_MSG = Constants.keyboardSettings == KeyboardState.RIGHT
            ? "You can move with the arrow keys! Let's find the door! ... But first I need to find something to protect myself with!! "
            : "You can move with the WASD keys! Let's find the door!    ... But first I need to find something to protect myself with!! ";
    public final static String PICK_UP_MSG = "Use C key to pick up the wand ";
    public final static String WAND_MSG = "Great! You can now shoot spells with Space! But be aware... of monsters... ";
    public final static String ENEMY_MSG = "Enemies have 100HP and you lose 1 life every time you get hit! ";
    public final static String POTION_MSG = "Use C to pick up potions; they restore your health! ";
   
    // CREDITS
    // The messages displayed during credits when the player win
    // We go by alphabetical order of last names or creator names
    // OBS! we had a bug in the LongMessage update, so the extra newlines are in order to work around the bug as it was a kinky situation to get out of.
    // Do not wary, this was intentional ;)
    static String doubleNewLine = "\n" + "\n";

    public final static String CREDITS_START = "'Gerald, the Book of Tearum Foliarum Saculum' " + doubleNewLine ;
    public final static String CREDITS_DEV_TEAM = "DEVELOPERS " + doubleNewLine + "Lilly Thi Bui, Othilie R Langholm, Marius Marthinsen" + "\n" + "Tamara Szekszardi, Emma Wergedahl " + doubleNewLine;
    public final static String CREDITS_GRAPHICS_TEAM = "GRAPHICS TEAM " + "\n" + "Othilie R Langholm, Tamara Szekszardi "+ doubleNewLine;
    public final static String CREDITS_TEAMPOSITION = "TEAMLEAD " + "\n" + "Lilly Thi Bui "+ doubleNewLine;
    public final static String CREDITS_CODEINSPO = "CODE INSPIRATIONS "+ "\n"+ "Timer for BossDragon: Credit to AminePaelo" + doubleNewLine + "Box 2D Resources: Credit to Connor Anderson" + "\n"+ "State and GameStateManager: Credit to Brent Aureli Codes" + doubleNewLine ;
    public final static String CREDITS_OSGRAPHICS = "OS ART "+ "\n" + "Wizard sprite sheet: Credit to bleutailfly" + doubleNewLine + "Bat sprite sheet: Credit to Bagzie" + "\n" + "Chest sprite sheet: Credit to Bonsaiheldin" + doubleNewLine + "Book sprite sheet: Credit to CraftPix.net 2D Game Asset" + "\n" +"BossDragon, Rat, Skeleton sprite sheet:" + doubleNewLine + "Credit to Jordan Irwin (AntumDeluge)"+ "\n" + "DragonFireSpell & FireSpell sprite sheet:" + doubleNewLine + "Credit to JosesAlotofthings" + "\n" +"HealthPotion sprite sheet: Credit to Rafaelchm" + doubleNewLine + "HP bar sprite sheet:" + "\n" +"intergalactic (author)" + doubleNewLine;    
    public final static String CREDITS_MUSIC = "MUSIC "+ "\n" + "Settings music, Level music:" + doubleNewLine + "Credit to Beau Buckley (Fantasy Musica)" + "\n" + "Boss music: Credit to Matthew Pablo" + doubleNewLine + "Opening music (intro):" + "\n" + "Credit to Of Far Different Nature" + doubleNewLine + "Defeat music: Credit to RandomMind" + "\n" +"Victory music:" + doubleNewLine + "Credit to Jonathan Shaw (InspectorJ)" + "\n" + "Menu music: Credit to Alexandr Zhelanov" + doubleNewLine + "Opening music (book gone):" + "\n" + "Credit to Alexandr Zhelanov" + doubleNewLine;
    public final static String CREDITS_SOUNDS = "SOUNDS "+ "\n"+ "Hurt sound: Credit to Badre_Eddine" + doubleNewLine + "Lightningspell sound:" + "\n" + "Credit to Michael Baradari" + doubleNewLine + "DragonFireSpell & FireSpell sound:" + "\n" + "Credit to Bart K." + doubleNewLine + "Walking sound: Credit to Jute" + "\n" + "Pick up wand sound: Credit to wobbleboxx" + doubleNewLine;
    public final static String CREDITS_LECTURERS_AND_TA = "A big thanks to lecturer Anya Helene Skrove Bagge"  + "\n" +"and TA's Gard, Casper and Jasmine "+ doubleNewLine;
    public final static String CREDITS_ENDING = "A game by Rosa Enhjørninger ";
    
    public static Set<String> loreSet = new HashSet<>();
    public static Set<String> messageSet = new HashSet<>();
    public static Set<String> creditsSet = new LinkedHashSet<String>();


    // Add all messages to the set
    static {
        loreSet.add(LORE); // the only way to do it as it is 

        messageSet.add("MOVE_MSG");
        messageSet.add("PICK_UP_MSG");
        messageSet.add("WAND_MSG");
        messageSet.add("ENEMY_MSG");
        messageSet.add("POTION_MSG");

        creditsSet.add(CREDITS_START);
        creditsSet.add(CREDITS_DEV_TEAM);
        creditsSet.add(CREDITS_GRAPHICS_TEAM);
        creditsSet.add(CREDITS_TEAMPOSITION);
        creditsSet.add(CREDITS_CODEINSPO);
        creditsSet.add(CREDITS_OSGRAPHICS);
        creditsSet.add(CREDITS_MUSIC);
        creditsSet.add(CREDITS_SOUNDS);
        creditsSet.add(CREDITS_LECTURERS_AND_TA);
        creditsSet.add(CREDITS_ENDING);

    }

    public static Set<String> getMessageSet() {
        return messageSet;
    }

    public static Set<String> getLoreSet() {
        return loreSet;
    }

    public static Set<String> getCreditsSet() {
        return creditsSet;
    }
    // public static LinkedList getCreditsList() {
    //     return creditsList;
    // }

    /**
     * Remove a message from the message set if the message has been displayed.
     * 
     * @param name of the message
     */
    public static void removeMessageLine(String name) {
        messageSet.remove(name);
    }

    /**
     * Remove a message from the lore set if the message has been displayed.
     * 
     * @param name of the message
     */
    public static void removeLoreLine(String name) {
        loreSet.remove(name);
    }

    /**
     * Remove a message from the credits set if the message has been displayed.
     * 
     * @param name of the message
     */
    public static void removeCreditsLine(String name) {
        creditsSet.remove(name);
    }
}
