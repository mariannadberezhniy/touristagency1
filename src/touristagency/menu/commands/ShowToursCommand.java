package touristagency.menu.commands;

public class ShowToursCommand implements Command {

    @Override
    public String getDescription() {
        return "Показати всі путівки";
    }

    @Override
    public void execute() {
        System.out.println("ShowToursCommand: Not implemented yet");
    }
}
