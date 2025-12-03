package touristagency.model;

import java.util.ArrayList;
import java.util.List;

public class Instruction {

    private List<String> steps = new ArrayList<>();

    public void addStep(String step) {
        steps.add(step);
    }

    public void removeStep(int index) {
        if (index >= 0 && index < steps.size()) {
            steps.remove(index);
        }
    }

    public List<String> getSteps() {
        return steps;
    }
}
