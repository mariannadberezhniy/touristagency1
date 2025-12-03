package touristagency.menu.commands;

public class DeleteTourCommand implements Command {

    @Override
    public String getDescription() {
        return "Видалити путівку";
    }

    @Override
    public void execute() {
        System.out.println("DeleteTourCommand: Not implemented yet");
    }
}
