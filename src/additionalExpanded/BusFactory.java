package additionalExpanded;

import abstractPart.*;

public class BusFactory {

//factory method to centralise objects based on the user input. It is cleaner than using if else, and it is maintainable

    public static BusManager createBus(String type,
                                       String vehicleId, String vehicleName, int capacity,
                                       String fuelType, String location, String status,
                                       String driverName, String busNumber, String routeAssigned) {
        switch (type.toLowerCase()) {

            case "city":
                return new CityBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, 20);

            case "express":
                return new ExpressBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, true);

            case "luxury":
                return new LuxuryBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, true);

            case "school":
                return new SchoolBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, "Green Hills School");

            case "tourist":
                return new TouristBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, "Eric Guide");

            case "electric":
                return new ElectricBus(vehicleId, vehicleName, capacity, fuelType, location, status,
                        driverName, busNumber, routeAssigned, 300);

            default:
                System.out.println("Invalid bus type.");
                return null;
        }
    }

}