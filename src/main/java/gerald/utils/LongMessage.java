package gerald.utils;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Set;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Queue;

import gerald.model.Constants;
import gerald.model.entities.player.Player;

/**
 * Long Message to give information about the lore of the game or the credits after the game
 */
public class LongMessage {
    private BitmapFont font;
    private String originalMsg;
    private ArrayList<ArrayList<Character>> twoDListString = new ArrayList<>(); // 2d array of all the text lines
    private String msg = "";
    private TextureRegion textBox;
    private SpriteBatch sb;

    // values for typing effect
    boolean writtenChar = false;
    boolean finishedTyping = false;
    boolean removeMessage = false;
    float waitDelay = 1f;
    float typingDelay = 0.1f;
    float timer = 0;
    int colIndex = 0; // keep track of col index in current line
    int rowIndex = 0; // keep track of row index in the 2d array of lines

    // values for the text box
    int margin = 100;
    int maxChar = 37; // max amount of characters in a line
    int width = 600;
    int height = 200;
    int shapeX = Constants.GAME_WIDTH / 2 - (width / 2);
    float shapeY = 0;
    int stopY = 350;
    int newLines = 0;
    private LinkedList<String> messagesQueue = new LinkedList<String>(); //queue of strings

    public LongMessage(Set<String> messages) {
        this.font = new BitmapFont();
        this.sb = new SpriteBatch();

        // create textbox texture
        Texture texture = new Texture(Gdx.files.internal("utils/easier-textbox.png"));
        this.textBox = new TextureRegion(texture, texture.getWidth() / 2, 0,
                texture.getWidth() / 2, texture.getHeight());

        calculateMaxChar();


        messagesQueue.addAll(messages); // Initialize with a set of messages
        while (!messagesQueue.isEmpty()) {
            loadNextMessage(); // Load the next message if there is any
        }
    }

    /**
     * Constructor to test methods of {@link PopUpMessage}.
     * 
     * @param msg     - message to be displayed
     * @param maxChar - max characters of a line
     */
    public LongMessage(String msg, int maxChar) {
        this.originalMsg = msg;
        this.maxChar = maxChar;

        createLinesOfText(this.originalMsg);
    }
    private void loadNextMessage() {
        if (!messagesQueue.isEmpty()) {
            this.originalMsg = messagesQueue.poll();
            createLinesOfText(this.originalMsg);
        }
    }

    /**
     * Updates the message to be displayed to create a typing effect.
     */
    public void update() {
        if (!finishedTyping) {
            timer += Gdx.graphics.getDeltaTime();
    
            if (timer > typingDelay) {
                if (colIndex < twoDListString.get(rowIndex).size()) {
                    char nextChar = twoDListString.get(rowIndex).get(colIndex);
                    msg += nextChar;
                    colIndex++;

                    if (nextChar == '\n') {
                        newLines++;
                        if (newLines == 3) {
                            newLines = 0;
                            msg = "";
                        }
                    }

                } else {
                    if (rowIndex < twoDListString.size() - 1) {
                        rowIndex++;
                        colIndex = 0;
                        if (!msg.endsWith("\n")){
                            msg += "\n";  // Add a newline when moving to the next row
                        }
                        newLines++;

                        if (newLines == 3) {
                            newLines = 0;
                            msg = "";  // Reset msg to start the first line again
                            if (!messagesQueue.isEmpty()) {
                                loadNextMessage();  // Load the next message
                            }
                        }
                    } else {
                        finishedTyping = true;
                    }
                }
                timer = 0; // Reset the timer after updating the text
            }
        } else {
            if (timer > waitDelay) {
                if (!messagesQueue.isEmpty()) {
                    loadNextMessage();
                    finishedTyping = false;
                } 
            }
        }
    }

    /**
     * Draws the long message.
     */
    public void draw() {
        float textHeight = font.getLineHeight();
        float textX = shapeX + margin;
        float textY = shapeY + (height + textHeight) / 2 +20;

        sb.begin();
        // draw textbox
        sb.draw(textBox, shapeX, shapeY, width, height);
        // draw text
        font.setColor(Color.BLACK);
        font.draw(sb, msg, textX, textY);
        sb.end();
    }

    /**
     * Breaks up the original text into lines of text in a 2d array to fit into the
     * message box.
     */
    private void createLinesOfText(String originalString) {
        int lengthOfText = 0;
        //Reset line count for every new message
        newLines = 0; 
        // go through all characters in the original message
        while (lengthOfText < originalString.length()) {
            // // split the text into rows and give a start index.
            ArrayList<Character> row = splitText(originalString, lengthOfText);

            while (lengthOfText < originalString.length()) {
                row = splitText(originalString, lengthOfText);
                lengthOfText += row.size();
                twoDListString.add(row);
            }
        }
    }

        private String rowToString(ArrayList<Character> row) {
            StringBuilder builder = new StringBuilder();
            for (Character ch : row) {
                builder.append(ch);
            }
            return builder.toString();
        }
    

    /**
     * Splits the original message from given index and up to the max amount of
     * characters of a line or until the end of the original message.
     * 
     * @param index - where to start from
     * @return list of characters representing a text line in a row
     */
    public ArrayList<Character> splitText(String originalString, int index) {
        ArrayList<Character> newLine = new ArrayList<>();
        int end = Math.min(index + maxChar, originalString.length());

        for (int i = index; i < end; i++) {
            newLine.add(originalString.charAt(i));
            if (originalString.charAt(i) == '\n') {
                return newLine;  // Return immediately when a newline character is encountered
            }
        }
    

        // Ensure we don't split in the middle of a word
        if (end < originalString.length() && originalString.charAt(end) != ' ') {
            while (!newLine.isEmpty() && newLine.get(newLine.size() - 1) != ' ') {
                newLine.remove(newLine.size() - 1);
            }
        }

        return newLine;
    }

    /**
     * Calculates the max amount of characters in a line based on font size, margin
     * and max width of the text box.
     */
    private void calculateMaxChar() {
        float charWidth = this.font.getLineHeight() / 2.8f;
        this.maxChar = (int) ((width - margin * 2) / charWidth);
    }

    public boolean removeMessage() {
        return this.removeMessage;
    }

    public void setMessage(boolean t) {
        this.removeMessage = t;
    }

    /* Methods needed to test methods of {@link PopUpMessage} */
    public String getOriginalMessage() {
        return this.originalMsg;
    }

    public ArrayList<ArrayList<Character>> getTwoDList() {
        return this.twoDListString;
    }
}
