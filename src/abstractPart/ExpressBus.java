package abstractPart;

public class ExpressBus extends BusManager{

    private boolean hasWIFI;

    public ExpressBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, boolean hasWIFI) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.hasWIFI = hasWIFI;
    }
    @Override
    public void startVehicle() {
        System.out.println("Express bus starting for high-speed travel.");
    }

    @Override
    public void calculateFuelConsumption() {
        System.out.println("Efficient fuel consumption on highways.");
    }

    @Override
    public void checkAvailability() {
        System.out.println("Express bus available for long-distance routes.");
    }

    public boolean isHasWIFI() {
        return hasWIFI;
    }

    public void setHasWIFI(boolean hasWIFI){
        this.hasWIFI= hasWIFI;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", WIFI is Available: " + hasWIFI;
    }
}
