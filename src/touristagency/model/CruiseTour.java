package touristagency.model;

public class CruiseTour extends Tour {

    public CruiseTour(String country, String transport, String food, int days, double price) {
        super("Cruise", country, transport, food, days, price);
    }
}
