package abstractPart;

//PART A --> An abstract class defines method signatures without implementation so that subclasses provide their own behavior.

public abstract class VehicleAbstract {

    private String vehicleId;
    private String vehicleName;
    private int capacity;
    private String fuelType;
    private String location;
    private String status;

    public VehicleAbstract(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.capacity = capacity;
        this.fuelType = fuelType;
        this.location = location;
        this.status = status;
    }

    public VehicleAbstract() {
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "VehicleAbstract{" +
                "vehicleId='" + vehicleId + '\'' +
                ", vehicleName='" + vehicleName + '\'' +
                ", capacity=" + capacity +
                ", fuelType='" + fuelType + '\'' +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
    public abstract void startVehicle();
    public abstract void stopVehicle();
    public abstract void calculateFuelConsumption();
    public abstract void checkAvailability();
    public abstract void assignRoute();
    public abstract void updateLocation();
    public abstract void performMaintenanceCheck();
    public abstract void generateVehicleReport();

    }

