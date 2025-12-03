package touristagency.model;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

public class TagSet {

    private Set<String> tags = new HashSet<>();

    public void addTag(String tag) {
        tags.add(tag);
    }

    public void removeTag(String tag) {
        tags.remove(tag);
    }

    public List<String> getTags() {
        return new ArrayList<>(tags);
    }
}
