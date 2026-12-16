package org.game.action;

import org.game.db.DbHelper;
import org.game.model.Block;
import org.game.model.RoundState;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Action: store <name> — saves the board state into the database.
 */
public class StoreAction implements GameAction {
    @Override
    public void run(RoundState state, String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: store <name>");
            return;
        }
        String name = tokens[1];

        StringBuilder serialized = new StringBuilder();
        for (Block b : state.getGrid().getBlocks()) {
            serialized.append(b.getName()).append(":")
                    .append(b.getRowPos()).append(":")
                    .append(b.getColPos()).append(";");
        }

        String sql = "INSERT INTO GAME_SNAPSHOTS (SNAP_NAME, SNAP_DATA) VALUES (?, ?)";
        try (Connection conn = DbHelper.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, name);
            pst.setString(2, serialized.toString());
            pst.executeUpdate();
            System.out.println("Stored snapshot: " + name);
        } catch (SQLException e) {
            System.out.println("Store failed: " + e.getMessage());
        }
    }

    @Override
    public String keyword() {
        return "store";
    }
}