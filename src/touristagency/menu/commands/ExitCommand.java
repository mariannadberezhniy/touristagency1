package touristagency.menu.commands;

public class ExitCommand implements Command {

    @Override
    public String getDescription() {
        return "Вийти з програми";
    }

    @Override
    public void execute() {
        System.out.println("Exiting...");
        System.exit(0);
    }
}
