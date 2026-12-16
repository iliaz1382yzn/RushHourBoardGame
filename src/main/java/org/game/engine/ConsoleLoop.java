package org.game.engine;

import org.game.action.GameAction;
import org.game.action.GuideAction;
import org.game.action.RestoreAction;
import org.game.action.SlideAction;
import org.game.action.StoreAction;
import org.game.model.RoundState;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Reads console input and dispatches to the matching GameAction.
 */
public class ConsoleLoop {
    private final RoundState state;
    private final Map<String, GameAction> registry;

    public ConsoleLoop(RoundState state) {
        this.state = state;
        this.registry = new HashMap<>();
        addAction(new SlideAction());
        addAction(new GuideAction());
        addAction(new StoreAction());
        addAction(new RestoreAction());
    }

    private void addAction(GameAction action) {
        registry.put(action.keyword().toLowerCase(), action);
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Rush Hour started. Type 'guide' for commands.");

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] tokens = line.split("\\s+");
            String key = tokens[0].toLowerCase();

            if (key.equals("exit")) {
                System.out.println("Bye!");
                break;
            }

            GameAction action = registry.get(key);
            if (action == null) {
                System.out.println("Unknown command. Type 'guide'.");
            } else {
                action.run(state, tokens);
            }
        }
        sc.close();
    }
}