public class Main {
    public static void main(String[] args) {
        TicketBooking tb = new TicketBooking();
      Runnable r1 = ()->{
        tb.bookTicket(2);
      };
      Runnable r2 = ()->{
        tb.bookTicket(3);
      };
      Runnable r3 = ()->{
        tb.bookTicket(2);
      };
      Thread t1 = new Thread(r1);
      Thread t2 = new Thread(r2);
      Thread t3 = new Thread(r3);
      t1.start();
      t2.start();
      t3.start();
      try{
        t1.join();
        t2.join();
        t3.join();
      }
      catch(InterruptedException e){
        System.err.println(e.getMessage());
      }
      System.out.println("Available tickets "+tb.getAvailableSeats());
    }
}
