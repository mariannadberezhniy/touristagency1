package touristagency.model;

public abstract class Tour {

    protected String type;
    protected String country;
    protected String transport;
    protected String food;
    protected int days;
    protected double price;
    protected TagSet tags;

    public Tour(String type, String country, String transport, String food, int days, double price) {
        this.type = type;
        this.country = country;
        this.transport = transport;
        this.food = food;
        this.days = days;
        this.price = price;
        this.tags = new TagSet();
    }

    public double getTotalPrice() {
        return price;
    }

    // Гетери
    public String getType() { return type; }
    public String getCountry() { return country; }
    public String getTransport() { return transport; }
    public String getFood() { return food; }
    public int getDays() { return days; }
    public double getPrice() { return price; }
    public TagSet getTags() { return tags; }

    @Override
    public String toString() {
        return type + " tour to " + country + " (" + days + " days, " + price + "$)";
    }
}
