import touristagency.menu.Menu;
import touristagency.menu.commands.*;

public class Main {
    public static void main(String[] args) {

        Menu menu = new Menu();

        menu.addCommand("create", new CreateTourCommand());
        menu.addCommand("show", new ShowToursCommand());
        menu.addCommand("update", new UpdateTourCommand());
        menu.addCommand("delete", new DeleteTourCommand());
        menu.addCommand("search", new SearchTourCommand());
        menu.addCommand("exit", new ExitCommand());
        menu.addCommand("help", new Command() {
            @Override
            public String getDescription() {
                return "Показати список команд";
            }

            @Override
            public void execute() {
                menu.showHelp();
            }
        });

        menu.run();
    }
}
