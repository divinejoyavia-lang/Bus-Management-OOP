package additionalExpanded;


public class Booking {

    private String bookingId;
    private Passenger Passenger;
    private  Ticket ticket;
    private String bookingDate;
    private String status;


    public Booking(String bookingId, Passenger passenger, Ticket ticket, String bookingDate, String status) {
        this.bookingId = bookingId;
        Passenger = passenger;
        this.ticket = ticket;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public Booking() {
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Passenger getPassenger() {
        return Passenger;
    }

    public void setPassenger(Passenger passenger) {
        Passenger = passenger;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
                "\nPassenger: " +Passenger +
                "\nTicket:\n" + ticket +
                "\nDate: " + bookingDate +
                "\nStatus: " + status;
    }

    public void confirmBooking() {
        if (status.equalsIgnoreCase("Cancelled")) {
            System.out.println("Cannot confirm a cancelled booking.");
        } else {
            status = "Confirmed";
            System.out.println("Booking confirmed.");
        }
    }

}
