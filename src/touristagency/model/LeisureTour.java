package touristagency.model;

public class LeisureTour extends Tour {

    public LeisureTour(String country, String transport, String food, int days, double price) {
        super("Leisure", country, transport, food, days, price);
    }
}
