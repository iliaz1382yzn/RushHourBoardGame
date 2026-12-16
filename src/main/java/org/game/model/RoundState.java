package org.game.model;

/**
 * Holds the grid, both target blocks, and whose turn it is.
 */
public class RoundState {
    private Grid grid;
    private Block humanCar;
    private Block botCar;
    private boolean humanTurn = true;

    public RoundState(Grid grid, Block humanCar, Block botCar) {
        this.grid = grid;
        this.humanCar = humanCar;
        this.botCar = botCar;
    }

    public Grid getGrid() { return grid; }
    public Block getHumanCar() { return humanCar; }
    public Block getBotCar() { return botCar; }
    public boolean isHumanTurn() { return humanTurn; }

    public void nextTurn() {
        this.humanTurn = !this.humanTurn;
    }
}