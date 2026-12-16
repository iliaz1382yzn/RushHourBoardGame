package org.game.action;

import org.game.model.RoundState;

/**
 * Shared contract for every console action in the game.
 */
public interface GameAction {
    void run(RoundState state, String[] tokens);
    String keyword();
}