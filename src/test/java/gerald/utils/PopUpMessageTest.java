package gerald.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData;

public class PopUpMessageTest {
    private String msg;
    private PopUpMessage message;
    private BitmapFont font;

    @BeforeAll
    static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationAdapter() {
        };
        new HeadlessApplication(listener, config);

        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = mock(GL20.class);

        Gdx.graphics = mock(Graphics.class);
        when(Gdx.graphics.getWidth()).thenReturn(600);

    }

    @BeforeEach
    public void setUp() {
        msg = "Hello world!";
        font = mock(BitmapFont.class);
        BitmapFontData mockFontData = mock(BitmapFontData.class);
        when(font.getData()).thenReturn(mockFontData);
        when(font.getLineHeight()).thenReturn(20f);
        message = new PopUpMessage(msg, font);
    }

    @Test
    public void sanityTestMessage() {
        // check that the original message gets initialized and remove message should be
        // false in the beginning
        assertEquals(msg, message.getOriginalMessage());
        assertFalse(message.getRemoveMessage());
    }

    /**
     * Test that the message is split into a 2D array. The 2D array is used for
     * showing lines of the message if the message is longer than the message box.
     */
    @Test
    public void createLinesOfTextTest() {
        // given - testing 1 row
        String msg = "Hello!";
        PopUpMessage message = new PopUpMessage(msg, font);

        // when -
        // after a pop up message is created, the original message should be created
        // into a 2d array
        List<List<Character>> twoDlist = message.getLinesOfText();

        // then - testing if the returned 2d array is equal to the expected 2D array
        List<List<Character>> finalList = new ArrayList<>();
        finalList.add(createRow(msg));

        assertEquals(finalList, twoDlist);
        assertEquals(finalList.size(), twoDlist.size());
    }

    /**
     * Test that the message is split into a 2D array. The 2D array is used for
     * showing lines of the message if the message is longer than the message box.
     */
    @Test
    public void createLinesOfTextTest2() {
        // given - testing 2 rows
        String msg2 = "Hello, this is a longer, little bit longer test to see if it splits in two! But it might not be long enough, so I will write some more. ";
        PopUpMessage message = new PopUpMessage(msg2, font);
        // when
        List<List<Character>> twoDlist = message.getLinesOfText();
        List<List<Character>> finalList2 = new ArrayList<>();
        finalList2.add(createRow("Hello, this is a longer, little bit longer "));
        finalList2.add(createRow("test to see if it splits in two! But it might "));
        finalList2.add(createRow("not be long enough, so I will write some more. "));
        // then
        assertEquals(finalList2, twoDlist);
        assertEquals(finalList2.size(), twoDlist.size());
    }

    /**
     * Test the helper method of createLinesOfText().
     */
    @Test
    public void splitTextTest() {
        // given
        String originalString = "Once upon a time there was a cute fox in the forest, that liked hiking. ";
        // when - split text from startIndex and up to max characters or end of original
        // string. The max char in this test is 47.
        int startIndex = 0;
        List<Character> list = message.splitText(originalString, startIndex);

        // then
        assertEquals(createRow("Once upon a time there was a cute fox in the "), list);

        // when - split from another index
        startIndex = 17;
        list = message.splitText(originalString, startIndex);
        // then
        assertEquals(createRow("there was a cute fox in the forest, that liked "), list);
    }

    @Test
    public void drawTest() {
        // given - mock
        SpriteBatch sb = mock(SpriteBatch.class);
        // when
        message.draw(sb);
        // then - verify draw and gets called
        verify(sb).draw(any(TextureRegion.class), anyFloat(), anyFloat(), anyFloat(), anyFloat());
    }

    @Test
    public void updateTest() {
        // when
        message.update(2f);
        // then - remove message should be false
        assertFalse(message.getRemoveMessage());

        // when we try to update the message a lot, the message should be finished
        // displaying
        for (int i = 0; i < 500; i++) {
            message.update(2f);
        }

        // then - remove message should be true
        assertTrue(message.getRemoveMessage());
    }

    /**
     * Splits a string into an array of characters
     * 
     * @param msg - message to split
     * @return - array of characters based on the message
     */
    private ArrayList<Character> createRow(String msg) {
        ArrayList<Character> row = new ArrayList<>();
        for (Character c : msg.toCharArray()) {
            row.add(c);
        }
        return row;
    }
}
