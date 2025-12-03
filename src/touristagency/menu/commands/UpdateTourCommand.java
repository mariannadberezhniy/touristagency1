package touristagency.menu.commands;

public class UpdateTourCommand implements Command {

    @Override
    public String getDescription() {
        return "Оновити існуючу путівку";
    }

    @Override
    public void execute() {
        System.out.println("UpdateTourCommand: Not implemented yet");
    }
}
