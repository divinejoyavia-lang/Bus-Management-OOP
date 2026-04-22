package Main;

import abstractPart.BusManager;
import additionalExpanded.*;

import java.util.Scanner;

//polymorphism is using the same method but give them a different behavior, depending on the object type
// user input, validate them, create objects, perform bookings, process payment, and display results.
public class BusSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Prompt, the bus factory and validate the bus

        //validate name using loop

        String name;

        do {
            System.out.print("Enter passenger name: ");
            name = scanner.nextLine();
        }
        while (InputValidator.isEmpty(name));

        //validating phone

        String phone;

        do {
            System.out.print("Enter phone number: ");
            phone = scanner.nextLine();
        } while (!InputValidator.isValidPhone(phone));

        //validating number

        int capacity;

        while (true) {
            System.out.print("Enter capacity: ");
            String input = scanner.nextLine();

            if (InputValidator.isValidNumber(input)) {
                capacity = Integer.parseInt(input);

                if (InputValidator.isPositiveNumber(capacity)) {
                    break;
                }
            }
        }






        System.out.println("Enter bus type: ");
        String type = scanner.nextLine();

        BusManager bus = BusFactory.createBus(
                type,
                "V001", "BusName", 60,
                "Diesel", "Kigali", "Active",
                "Driver1", "BUS123", "Route1"
        );

        if(bus == null){
            System.out.println("Invalid bus type. Try again. ");
            return;

        }
        //2. Create a passenger

        Passenger passenger = new Passenger("P001", "Avia", "0787571018", "avia@gmail.com");


        //3. Creating a ticket

        Ticket ticket = new Ticket("T001", passenger, bus, 5, 2000);

        //4. Booking

        Booking booking = new Booking("B001", passenger, ticket, "2026-04-17", "Pending");
        booking.confirmBooking();

        //5. payment

        Payment payment = new Payment( "PAY001", 2000, "MOMO", "Pending");
        payment.processPayment();

        //6. Display all

        System.out.println("\n==== SYSTEM SUMMARY ====");

        System.out.println("\n--- BUS DETAILS ---");
        System.out.println(bus);

        System.out.println("\n--- PASSENGER DETAILS ---");
        System.out.println(passenger);

        System.out.println("\n--- TICKET DETAILS ---");
        System.out.println(ticket);

        System.out.println("\n--- BOOKING DETAILS ---");
        System.out.println(booking);

        System.out.println("\n--- PAYMENT DETAILS ---");
        System.out.println(payment);
    }
}