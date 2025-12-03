package touristagency.model;

public class ExcursionTour extends Tour {

    public ExcursionTour(String country, String transport, String food, int days, double price) {
        super("Excursion", country, transport, food, days, price);
    }
}
