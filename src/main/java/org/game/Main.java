package org.game;

import org.game.db.DbHelper;
import org.game.engine.ConsoleLoop;
import org.game.model.Axis;
import org.game.model.Block;
import org.game.model.Grid;
import org.game.model.RoundState;

/**
 * Entry point for the Rush Hour board game.
 */
public class Main {
    public static void main(String[] args) {
        DbHelper.prepare();

        // 6x10 grid (different size from the previous versions)
        Grid grid = new Grid(6, 10);

        Block humanCar = new Block("HumanCar", 2, Axis.HORIZONTAL, 2, 1, true);
        Block botCar   = new Block("BotCar",   2, Axis.HORIZONTAL, 5, 9, true);

        grid.place(humanCar);
        grid.place(botCar);

        // two neutral obstacles this time
        grid.place(new Block("Wall1", 2, Axis.VERTICAL, 1, 4, false));
        grid.place(new Block("Wall2", 3, Axis.VERTICAL, 3, 7, false));

        RoundState state = new RoundState(grid, humanCar, botCar);
        System.out.println(grid);

        ConsoleLoop loop = new ConsoleLoop(state);
        loop.start();
    }
}