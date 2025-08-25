package gerald.utils;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import gerald.model.Constants;

/**
 * Pop up message to give information to the user during the game.
 */
public class PopUpMessage {
    private TextureRegion textBox;
    private BitmapFont font;

    private List<List<Character>> linesOfText = new ArrayList<>();
    private String originalMsg;
    private String currentMsg = "";

    // Values for typing effect
    private boolean writtenChar = false;
    private boolean finishedTyping = false;
    private boolean wait = false;
    private boolean moveDown = false;
    private boolean removeMessage = false;
    private float waitDelay = 1f;
    private float typingDelay = Constants.typingDelay;
    private float timer = 0;
    private int colIndex = 0; // keep track of col index in current line
    private int rowIndex = 0; // keep track of row index in the 2d array of lines

    // Values for the text box
    private int margin = 80;
    private int maxChar; // max amount of characters in a line
    private int boxWidth = 300;
    private int boxHeight = 100;
    private int initialWidth = 0;
    private int shapeX = 0;
    private float shapeY = 0;
    private int stopY = 20; // when the box should stop moving in y direction
    private float currentScale = 1f; // scale used for font

    public PopUpMessage(String msg, BitmapFont font) {
        this.originalMsg = msg;
        this.font = font;

        loadTextures(new Texture(Gdx.files.internal("utils/easier-textbox.png")));
        initializeVariables(Gdx.graphics.getWidth());
        calculateMaxChar();

        // breaks up the message into a 2d array.
        createLinesOfText(this.originalMsg);
    }

    /**
     * Load textbox texture to represent the message box.
     */
    private void loadTextures(Texture texture) {
        this.textBox = new TextureRegion(texture, texture.getWidth() / 2, 0,
                texture.getWidth() / 2, texture.getHeight());
    }

    /**
     * Initialize variables depending on the size of the window.
     */
    private void initializeVariables(int width) {
        // calculate width of screen and center shapeX
        initialWidth = width;

        boxWidth = initialWidth - (50 * 2);
        shapeX = (initialWidth - boxWidth) / 2;

        // change variables if the window is very big
        if (initialWidth > 1200) {
            currentScale = 2.3f;
            margin = 140;
            boxHeight = 140;
        } else if (initialWidth > 700) {
            currentScale = 1.4f;
        }

        this.font.getData().setScale(currentScale);
    }

    /**
     * Updates the message to be displayed to create a typing effect.
     */
    public void update(float dt) {
        updatePosition();

        timer += dt;

        if (!finishedTyping) {
            updateTypingInProgress();
        } else {
            updateTypingFinished();
        }
    }

    /**
     * Updates the position of the textbox to either fade in or fade out.
     */
    private void updatePosition() {
        // move box up for fading in effect
        if (!moveDown && shapeY < stopY) {
            this.shapeY += 0.5f;
        } else if (moveDown && shapeY > -boxHeight) { // move box down for fading out effect
            this.shapeY -= 0.5f;
            if (shapeY <= -boxHeight) { // checks if the box is done moving and can be removed
                this.removeMessage = true;
            }
        }
    }

    private void updateTypingInProgress() {
        // check if there are still characters to be typed
        if (colIndex < linesOfText.get(rowIndex).size() && !writtenChar) {
            this.currentMsg += linesOfText.get(rowIndex).get(colIndex);
            writtenChar = true;
        }

        // check if we have reached the end of the line
        if (colIndex == linesOfText.get(rowIndex).size() - 1) {
            // get next line if there are more
            if (rowIndex < linesOfText.size() - 1) {
                wait = true; // we want to wait before typing the next line
                waitDelay += timer;
                rowIndex++; // go to next line
            } else {
                finishedTyping = true;
                waitDelay += timer + 1f; // set the time delay before we remove the message
            }
        }

        typingDelay();
    }

    /**
     * Handles the delay for typing effect. It either goes to the next character in
     * the current line or waits before resetting the current line.
     */
    private void typingDelay() {
        if (timer > typingDelay) {
            // if we don't need to wait go to next character in line
            if (!wait) {
                timer = 0; // reset timer
                colIndex++;
                writtenChar = false;
            } else {
                // wait before starting the next line
                if (timer > waitDelay) {
                    this.currentMsg = ""; // reset current line
                    colIndex = -1; // reset col index to start at the beginning of a new line
                    wait = false;
                }
            }
        }
    }

    /**
     * Waits for a certain time before removing the message
     */
    private void updateTypingFinished() {
        if (timer > waitDelay) {
            moveDown = true;
        }
    }

    /**
     * Draws the pop up message.
     */
    public void draw(SpriteBatch sb) {
        float textHeight = font.getLineHeight();
        float textX = shapeX + margin;
        float textY = shapeY + (boxHeight + textHeight) / 2 - 2;

        sb.begin();
        // draw textbox
        sb.draw(textBox, shapeX, shapeY, boxWidth, boxHeight);
        // draw text
        font.draw(sb, currentMsg, textX, textY);
        font.setColor(Color.BLACK);
        sb.end();
    }

    /**
     * Breaks up the original text into lines of text in a 2d array to fit into the
     * message box.
     */
    public void createLinesOfText(String originalString) {
        int lengthOfText = 0;

        // go through all characters in the original message
        while (lengthOfText < originalString.length()) {
            // split the text into rows and give a start index.
            List<Character> row = splitText(originalString, lengthOfText);
            // add the length of the row to lengthOfText to keep track of where we should
            // start the next row
            lengthOfText += row.size();
            linesOfText.add(row);
        }
    }

    /**
     * Splits the original message from given index and up to the max amount of
     * characters of a line or until the end of the original message. It is public
     * so that it can be tested in {@link PopUpMessageTest}.
     * 
     * @param index - where to start from
     * @return list of characters representing a text line in a row
     */
    public List<Character> splitText(String originalString, int index) {
        List<Character> newLine = new ArrayList<>();

        // add each character up to max character of a line
        for (int i = index; i < originalString.length(); i++) {
            if (newLine.size() < maxChar) {
                newLine.add(originalString.charAt(i));
            } else {
                break;
            }
        }

        // check if we cut the text in the middle of a word:
        if (originalString.length() > newLine.size()) {
            // get the next character in the original message
            int nextIndex = index + newLine.size() - 1;
            Character nextChar = originalString.charAt(nextIndex);

            // if it is in a middle of a word we want to backtrack
            if (nextChar != ' ') {
                int currentIndex = newLine.size() - 1;
                Character lastChar = newLine.get(currentIndex);

                while (lastChar != ' ') {
                    newLine.remove((int) currentIndex);
                    currentIndex--;
                    lastChar = newLine.get(currentIndex);
                }
            }
        }
        return newLine;
    }

    /**
     * Calculates the max amount of characters in a line based on font size, margin
     * and max width of the text box.
     */
    public void calculateMaxChar() {
        float charWidth = this.font.getLineHeight() / 2.8f;
        margin *= currentScale;
        this.maxChar = (int) ((boxWidth - margin * 2) / charWidth);
    }

    /**
     * Decides if a message should be removed.
     * 
     * @return true or false
     */
    public boolean getRemoveMessage() {
        return this.removeMessage;
    }

    /* Methods needed to test methods of {@link PopUpMessage} */
    public String getOriginalMessage() {
        return this.originalMsg;
    }

    public List<List<Character>> getLinesOfText() {
        return this.linesOfText;
    }
}
