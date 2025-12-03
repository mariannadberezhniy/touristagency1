package touristagency.menu.commands;

public class CreateTourCommand implements Command {

    @Override
    public String getDescription() {
        return "Створити нову путівку";
    }

    @Override
    public void execute() {
        System.out.println("CreateTourCommand: Not implemented yet");
    }
}
