package touristagency.menu;

import touristagency.menu.commands.Command;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {

    private Map<String, Command> commands = new HashMap<>();

    public void addCommand(String key, Command command) {
        commands.put(key, command);
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("=== Tourist Agency Menu ===");

        while (true) {
            System.out.print("> ");
            input = sc.nextLine();

            if (!commands.containsKey(input)) {
                System.out.println("Unknown command. Type 'help'.");
                continue;
            }

            commands.get(input).execute();
        }
    }

    public void showHelp() {
        System.out.println("Available commands:");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue().getDescription());
        }
    }
}
