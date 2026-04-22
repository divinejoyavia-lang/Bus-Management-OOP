package additionalExpanded;

import abstractPart.BusManager;

public class ReportSystem{

    //using objects because they hold the data. String do not.

    //booking report
    public void generateBookingReport(Booking booking) {
        System.out.println("---- Booking Report ----");
        System.out.println(booking);
    }
//revenue report

    public void generateRevenueReport(Payment payment) {
        System.out.println("---- Revenue Report ----");
        System.out.println("Total Revenue: " + payment.getAmount());
    }

    //bus usage report
    public void generateBusUsageReport(BusManager bus) {
        System.out.println("---- Bus Usage Report ----");
        System.out.println(bus);
    }
//passenger report

    public void generatePassengerReport(Passenger passenger) {
        System.out.println("---- Passenger Report ----");
        System.out.println(passenger);
    }



}
