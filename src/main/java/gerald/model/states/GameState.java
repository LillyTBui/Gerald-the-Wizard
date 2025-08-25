package gerald.model.states;

//This enum differentiates between the different states, and what the viewer should see on their screen
//OBS this can also help when needing tp stop enemies and player while getting a tutorial (how to move etc)
public enum GameState {
    MENU, SETTINGS, GAME, GAME_OVER, TUT, LVL1, LVL2, LVL3, LVL4, LVLFinal_BOSS, LVLFinal_VICTORY, LORE, BOOK_GONE_LORE;

    public static GameState state = MENU;
}
