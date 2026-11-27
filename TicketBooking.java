class TicketBooking {
    private int availableSeats = 5;

    synchronized void bookTicket(int seat) {
        if (seat < 0) {
            System.out.println("Select the seat !");
            return;
        } else if (seat > availableSeats) {
            System.out.println("only " + availableSeats + " are remaining");
            return;
        } else if (seat <= availableSeats) {
            availableSeats = availableSeats - seat;

        }
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;

    }
}