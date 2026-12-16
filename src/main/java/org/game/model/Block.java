package org.game.model;

/**
 * A 1-dimensional block of length L on the grid.
 */
public class Block {
    private final String name;
    private final int span;
    private final Axis axis;
    private final boolean target;

    private int rowPos;
    private int colPos;

    public Block(String name, int span, Axis axis, int rowPos, int colPos, boolean target) {
        this.name = name;
        this.span = span;
        this.axis = axis;
        this.rowPos = rowPos;
        this.colPos = colPos;
        this.target = target;
    }

    public String getName() { return name; }
    public int getSpan() { return span; }
    public Axis getAxis() { return axis; }
    public boolean isTarget() { return target; }
    public int getRowPos() { return rowPos; }
    public int getColPos() { return colPos; }
    public void setRowPos(int rowPos) { this.rowPos = rowPos; }
    public void setColPos(int colPos) { this.colPos = colPos; }

    /**
     * Checks whether this block covers the given cell.
     */
    public boolean covers(int r, int c) {
        if (axis == Axis.HORIZONTAL) {
            return rowPos == r && c >= colPos && c < colPos + span;
        } else {
            return colPos == c && r >= rowPos && r < rowPos + span;
        }
    }
}