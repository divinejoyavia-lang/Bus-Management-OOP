package abstractPart;

public class LuxuryBus extends BusManager{

    private boolean hasAirConditioning;

    public LuxuryBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, boolean hasAirConditioning) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.hasAirConditioning = hasAirConditioning;
    }

    public boolean isHasAirConditioning() {
        return hasAirConditioning;
    }

    public void setHasAirConditioning(boolean hasAirConditioning) {
        this.hasAirConditioning = hasAirConditioning;
    }

    @Override
    public String toString() {
        return super.toString() +
                " , hasAirConditioning: " + hasAirConditioning;
    }

    @Override
    public void startVehicle() {
        System.out.println("The luxury bus in on the move");
    }
    @Override
    public void calculateFuelConsumption() {
        System.out.println("Efficient fuel consumption on highways.");
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("The luxury bus successfully offered its premium service");
    }


}
