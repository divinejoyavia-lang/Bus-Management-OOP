package abstractPart;

public class ElectricBus extends BusManager{

    private int batteryCapacity;

    public ElectricBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, int batteryCapacity) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", batteryCapacity: " + batteryCapacity;
    }

    @Override
    public void startVehicle() {
        System.out.println("Electric starts at a high speed, and silently. ");
    }

    @Override
    public void calculateFuelConsumption() {
        System.out.println("Electric bus does not consume fuel.");
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("The electric bus is relatively faster");
    }


}
