package abstractPart;

public class CityBus extends BusManager{

    private int numberOfStops;

    public CityBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, int numberOfStops) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.numberOfStops = numberOfStops;
    }

    public int getNumberOfStops() {
        return numberOfStops;
    }

    public void setNumberOfStops(int numberOfStops) {
        this.numberOfStops = numberOfStops;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", numberOfStops: " + numberOfStops;
    }

    //the 3 methods of my choice

    @Override
    public void startVehicle() {
        System.out.println("City bus starting and making frequent stops.");
    }

    @Override
    public void calculateFuelConsumption() {
        System.out.println("Higher fuel consumption due to stop-and-go traffic.");
    }

    @Override
    public void checkAvailability() {
        System.out.println("City bus runs frequently in urban areas.");
    }

}
