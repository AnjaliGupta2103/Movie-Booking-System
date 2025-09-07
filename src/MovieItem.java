
public class MovieItem {
    private int id;
    private String title;
    private String showtime;
    private double price;

    public MovieItem(int id, String title, String showtime, double price) {
        this.id = id;
        this.title = title;
        this.showtime = showtime;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getShowtime() {
        return showtime;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return title + " - " + showtime + " - ₹" + price;
    }
}
