/** Level 2: books and displays a movie ticket. */
public class MovieTicketBooking {
    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket("", "", 0);
        ticket.bookTicket("Interstellar", "C12", 250);
        ticket.displayTicketDetails();
    }
}

class MovieTicket {
    private String movieName;
    private String seatNumber;
    private double price;
    public MovieTicket(String movieName, String seatNumber, double price) {
        this.movieName = movieName; this.seatNumber = seatNumber; this.price = price;
    }
    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public void bookTicket(String movieName, String seatNumber, double price) {
        this.movieName = movieName; this.seatNumber = seatNumber; this.price = price;
    }
    public void displayTicketDetails() {
        System.out.println("Movie: " + movieName + ", Seat: " + seatNumber + ", Price: " + price);
    }
}
