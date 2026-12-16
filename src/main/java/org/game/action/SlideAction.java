package org.game.action;

import org.game.bot.RandomBot;
import org.game.model.Block;
import org.game.model.Grid;
import org.game.model.RoundState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Action: slide <blockName> <delta>
 * Handles the human slide, then lets the bot take its random reply.
 */
public class SlideAction implements GameAction {
    private static final Logger log = LoggerFactory.getLogger(SlideAction.class);

    @Override
    public void run(RoundState state, String[] tokens) {
        if (tokens.length != 3) {
            System.out.println("Usage: slide <blockName> <delta>");
            return;
        }

        String blockName = tokens[1];
        int delta;
        try {
            delta = Integer.parseInt(tokens[2]);
        } catch (NumberFormatException e) {
            System.out.println("Delta must be a whole number.");
            return;
        }

        Grid grid = state.getGrid();
        Block block = grid.findByName(blockName);

        if (block == null) {
            System.out.println("No such block: " + blockName);
            return;
        }
        if (!grid.canSlide(block, delta)) {
            System.out.println("Slide rejected: blocked or out of bounds.");
            return;
        }

        grid.slide(block, delta);
        log.info("Human slid " + blockName + " by " + delta);
        System.out.println("Slid " + blockName + " by " + delta);
        System.out.println(grid);

        if (grid.hasSideExited(state.getHumanCar(), state.getBotCar(), true)) {
            System.out.println("Human wins!");
            return;
        }

        state.nextTurn();
        System.out.println("Bot's turn...");

        RandomBot.Move botMove = RandomBot.pickMove(grid);
        if (botMove != null) {
            grid.slide(botMove.block, botMove.delta);
            log.info("Bot slid " + botMove.block.getName() + " by " + botMove.delta);
            System.out.println("Bot slid " + botMove.block.getName() + " by " + botMove.delta);
            System.out.println(grid);

            if (grid.hasSideExited(state.getHumanCar(), state.getBotCar(), false)) {
                System.out.println("Bot wins!");
                return;
            }
        } else {
            System.out.println("Bot has no valid move.");
        }

        state.nextTurn();
        System.out.println("Your turn.");
    }

    @Override
    public String keyword() {
        return "slide";
    }
}