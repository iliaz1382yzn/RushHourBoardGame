package org.game.action;

import org.game.model.RoundState;

/**
 * Action: guide — prints the available commands.
 */
public class GuideAction implements GameAction {
    @Override
    public void run(RoundState state, String[] tokens) {
        System.out.println("Available commands:");
        System.out.println("  slide <blockName> <delta> - slide a block by delta cells");
        System.out.println("  store <name>              - save the current board to the database");
        System.out.println("  restore <name>            - load a saved board from the database");
        System.out.println("  guide                     - show this menu");
        System.out.println("  exit                      - quit the game");
    }

    @Override
    public String keyword() {
        return "guide";
    }
}