package org.game.bot;

import org.game.model.Block;
import org.game.model.Grid;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Very simple opponent: collects all valid one-move slides
 * and picks one at random with uniform probability.
 */
public class RandomBot {

    /** Simple data holder: "slide this block by this delta". */
    public static class Move {
        public final Block block;
        public final int delta;

        public Move(Block block, int delta) {
            this.block = block;
            this.delta = delta;
        }
    }

    private static final Random RNG = new Random();

    /**
     * Enumerates every valid slide reachable in one turn, then returns one at random.
     * Returns null if no move is possible.
     */
    public static Move pickMove(Grid grid) {
        List<Move> options = new ArrayList<>();

        for (Block b : grid.getBlocks()) {
            // positive direction
            for (int d = 1; d <= 6; d++) {
                if (grid.canSlide(b, d)) options.add(new Move(b, d));
                else break;
            }
            // negative direction
            for (int d = -1; d >= -6; d--) {
                if (grid.canSlide(b, d)) options.add(new Move(b, d));
                else break;
            }
        }

        if (options.isEmpty()) return null;
        return options.get(RNG.nextInt(options.size()));
    }
}