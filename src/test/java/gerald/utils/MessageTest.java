package gerald.utils;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.Test;

import gerald.utils.Messages;

public class MessageTest {
    @Test
    public void sanityMessageTest(){
        Messages messages = new Messages();

        Set<String> messageList = Messages.getMessageSet();
        // the message list should not be 0
        int length = messageList.size();
        assertNotEquals(0, length);

        // try removing a message and the list size should decrease
        Messages.removeMessageLine("MOVE_MSG");
        assertTrue(length > messageList.size());
    }
}
