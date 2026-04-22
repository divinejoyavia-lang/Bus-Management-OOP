package abstractPart;

public class TouristBus extends BusManager{

    private  String tourGuideName;

    public TouristBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, String tourGuideName) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.tourGuideName = tourGuideName;
    }

    public String getTourGuideName() {

        return tourGuideName;
    }

    public void setTourGuideName(String tourGuideName) {

        this.tourGuideName = tourGuideName;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", tourGuideName: " + tourGuideName;
    }

    @Override
    public void startVehicle() {
        System.out.println("The tourist bus starts uses many routes. ");
    }

    @Override
    public void calculateFuelConsumption() {
        System.out.println("They consume a lot due to many stops.");
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("The tourist bus has guided trips. ");
    }

}
