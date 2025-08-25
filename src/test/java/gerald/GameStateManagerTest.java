package gerald;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import gerald.model.states.GameStateManager;
import gerald.model.states.State;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;
import java.util.Stack;

public class GameStateManagerTest {
    private static GameStateManager stateManager;
    private static State mockState;
    private static Stack<State> stackState;

    @BeforeEach
    public void setUp() throws Exception {
        stateManager = new GameStateManager();
        mockState = mock(State.class);

        // access private field "states"
        Field states = GameStateManager.class.getDeclaredField("states");
        states.setAccessible(true);
        stackState = (Stack<State>) states.get(stateManager);
    }

    @Test
    public void pushTest() {
        // given
        stateManager.push(mockState);
        // then
        assertFalse(stackState.isEmpty());
        // when
        stateManager.push(mockState);
        // then
        assertEquals(2, stackState.size());
    }

    @Test
    public void popTest() {
        // given
        stateManager.push(mockState);
        // when
        stateManager.pop();
        // then
        assertEquals(0, stackState.size());
    }

    @Test
    public void setTest() {
        // given
        stateManager.push(mockState);
        // when
        stateManager.set(mockState);
        // then
        assertEquals(1, stackState.size());
    }

    @Test
    public void updateTest() {
        // given
        doNothing().when(mockState).update(anyFloat());
        stateManager.push(mockState);

        // when
        stateManager.update(1);

        // then - verify update of mockstate got called
        verify(mockState).update(anyFloat());
    }

    @Test
    public void resizeTest(){
        // given
        doNothing().when(mockState).resize(anyInt(), anyInt());
        stateManager.push(mockState);
        // when
        stateManager.resize(anyInt(), anyInt());

        // then - verify resize of mockstate got called
        verify(mockState).resize(anyInt(), anyInt());
    }

    @Test
    public void renderTest(){
        // given
        SpriteBatch mockSpriteBatch = mock(SpriteBatch.class);
        doNothing().when(mockState).render(mockSpriteBatch);

        // when
        stateManager.push(mockState);
        stateManager.render(mockSpriteBatch);

        // then 
        verify(mockState).render(any(SpriteBatch.class));
    }

    @Test
    public void disposeTest(){
        // given
        doNothing().when(mockState).dispose();
        stateManager.push(mockState);
        stateManager.push(mockState);
        // when
        stateManager.dispose();
        // then
        verify(mockState, times(2)).dispose();
    }
}
