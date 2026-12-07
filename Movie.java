class Movie {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;
    Movie(String movieName, double ticketPrice, int availableSeats) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
        this.bookedSeats = 0;
    }
    void bookTickets(int seats) {
        if (seats <= 0) {
            System.out.println("Invalid number of tickets!");
        }
        else if (seats <= availableSeats) {
            availableSeats = availableSeats - seats;
            bookedSeats = bookedSeats + seats;
            System.out.println(seats + " tickets booked successfully!");
            System.out.println("Total Amount: Rs." + (seats * ticketPrice));
        }
        else {
            System.out.println("Booking failed! Not enough available seats.");
        }
    }
    void cancelTickets(int seats) {
        if (seats <= 0) {
            System.out.println("Invalid cancellation request!");
        }
        else if (seats <= bookedSeats) {
            bookedSeats = bookedSeats - seats;
            availableSeats = availableSeats + seats;
            System.out.println(seats + " tickets cancelled successfully!");
        }
        else {
            System.out.println("Cancellation failed! Invalid number of tickets.");
        }
    }
    void displaySeats() {
        System.out.println("\n------ Movie Details ------");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: Rs." + ticketPrice);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);
        System.out.println("---------------------------");
    }
    public static void main(String[] args) {
        Movie m1 = new Movie("Avengers", 200, 50);
        Movie m2 = new Movie("Leo", 150, 40);
        System.out.println("Movie 1:");
        m1.displaySeats();
        m1.bookTickets(10);
        m1.bookTickets(45);
        m1.displaySeats();
        m1.cancelTickets(5);
        m1.displaySeats();
        System.out.println("\nMovie 2:");
        m2.displaySeats();
        m2.bookTickets(15);
        m2.displaySeats();
        m2.cancelTickets(3);
        m2.displaySeats();
    }
}
