package abstractPart;

public class SchoolBus extends BusManager{

    private String schoolName;

    public SchoolBus(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned, String schoolName) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status, driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    @Override
    public String toString() {
        return super.toString()  +
                ", schoolName: " + schoolName;
    }

    @Override
    public void startVehicle() {
        System.out.println("The school bus starts with safety checks for students.");
    }

    @Override
    public void calculateFuelConsumption() {
        System.out.println("Efficient fuel consumption on roads.");
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("The school bus has fixed routes");
    }

}
