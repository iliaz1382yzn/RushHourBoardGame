package org.game.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The NxM grid holding blocks and enforcing sliding + winning rules.
 */
public class Grid {
    private final int totalRows;
    private final int totalCols;
    private final List<Block> blocks;

    public Grid(int totalRows, int totalCols) {
        this.totalRows = totalRows;
        this.totalCols = totalCols;
        this.blocks = new ArrayList<>();
    }

    public void place(Block b) {
        blocks.add(b);
    }

    public List<Block> getBlocks() {
        return blocks;
    }

    public Block findByName(String name) {
        for (Block b : blocks) {
            if (b.getName().equals(name)) return b;
        }
        return null;
    }

    /**
     * Validates a slide of block b by delta cells.
     */
    public boolean canSlide(Block b, int delta) {
        if (delta == 0) return false;

        int r = b.getRowPos();
        int c = b.getColPos();
        if (b.getAxis() == Axis.HORIZONTAL) c += delta;
        else r += delta;

        if (!b.isTarget()) {
            if (b.getAxis() == Axis.HORIZONTAL) {
                if (c < 0 || c + b.getSpan() > totalCols) return false;
            } else {
                if (r < 0 || r + b.getSpan() > totalRows) return false;
            }
        } else {
            if (b.getAxis() == Axis.HORIZONTAL) {
                if (c < 0 || (c + b.getSpan() > totalCols && delta < 0)) return false;
            } else {
                if (r < 0 || r + b.getSpan() > totalRows) return false;
            }
        }

        Block candidate = new Block(b.getName(), b.getSpan(), b.getAxis(), r, c, b.isTarget());
        for (Block other : blocks) {
            if (other == b) continue;
            if (sharesCell(candidate, other)) return false;
        }
        return true;
    }

    /**
     * Applies a validated slide.
     */
    public void slide(Block b, int delta) {
        if (b.getAxis() == Axis.HORIZONTAL) {
            b.setColPos(b.getColPos() + delta);
        } else {
            b.setRowPos(b.getRowPos() + delta);
        }
    }

    /**
     * Checks whether the current side's target block has exited.
     */
    public boolean hasSideExited(Block humanCar, Block botCar, boolean humanTurn) {
        if (humanTurn) {
            return humanCar.getColPos() + humanCar.getSpan() > totalCols;
        } else {
            return botCar.getColPos() < 0;
        }
    }

    private boolean sharesCell(Block a, Block b) {
        for (int r = 0; r < totalRows; r++) {
            for (int c = 0; c < totalCols; c++) {
                if (a.covers(r, c) && b.covers(r, c)) return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  ");
        for (int c = 0; c < totalCols; c++) {
            sb.append((char) ('a' + c)).append(" ");
        }
        sb.append("\n");
        for (int r = 0; r < totalRows; r++) {
            sb.append(r + 1).append(" ");
            if (r + 1 < 10) sb.append(" ");
            for (int c = 0; c < totalCols; c++) {
                boolean filled = false;
                for (Block b : blocks) {
                    if (b.covers(r, c)) {
                        sb.append(b.getName().charAt(0)).append(" ");
                        filled = true;
                        break;
                    }
                }
                if (!filled) sb.append(". ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}