package touristagency.model;

import java.util.ArrayList;
import java.util.List;

public class Agency {

    private List<Tour> tours = new ArrayList<>();

    public void addTour(Tour tour) {
        tours.add(tour);
    }

    public void removeTour(Tour tour) {
        tours.remove(tour);
    }

    public void updateTour(Tour tour) {
    }

    public List<Tour> searchTours(String criteria) {
        return new ArrayList<>();
    }

    public List<Tour> sortToursByPrice() {
        return new ArrayList<>(tours);
    }

    public List<Tour> sortToursByDays() {
        return new ArrayList<>(tours);
    }

    public List<Tour> getTours() {
        return tours;
    }
}
