package touristagency.menu.commands;

public class SearchTourCommand implements Command {

    @Override
    public String getDescription() {
        return "Пошук путівки";
    }

    @Override
    public void execute() {
        System.out.println("SearchTourCommand: Not implemented yet");
    }
}
