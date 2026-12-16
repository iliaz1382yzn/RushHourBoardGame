package org.game.action;

import org.game.db.DbHelper;
import org.game.model.Block;
import org.game.model.RoundState;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Action: restore <name> — loads a saved board state from the database.
 */
public class RestoreAction implements GameAction {
    @Override
    public void run(RoundState state, String[] tokens) {
        if (tokens.length != 2) {
            System.out.println("Usage: restore <name>");
            return;
        }
        String name = tokens[1];

        String sql = "SELECT SNAP_DATA FROM GAME_SNAPSHOTS WHERE SNAP_NAME = ?";
        try (Connection conn = DbHelper.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, name);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                String data = rs.getString("SNAP_DATA");
                for (String entry : data.split(";")) {
                    if (entry.isBlank()) continue;
                    String[] parts = entry.split(":");
                    String blockName = parts[0];
                    int row = Integer.parseInt(parts[1]);
                    int col = Integer.parseInt(parts[2]);

                    Block b = state.getGrid().findByName(blockName);
                    if (b != null) {
                        b.setRowPos(row);
                        b.setColPos(col);
                    }
                }
                System.out.println("Restored snapshot: " + name);
                System.out.println(state.getGrid());
            } else {
                System.out.println("Snapshot not found: " + name);
            }
        } catch (SQLException e) {
            System.out.println("Restore failed: " + e.getMessage());
        }
    }

    @Override
    public String keyword() {
        return "restore";
    }
}