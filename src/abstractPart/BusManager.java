package abstractPart;

//PART A

public class BusManager extends VehicleAbstract  implements BookableInterface, TrackableInterface {
    private String driverName;
    private String busNumber;
    private String routeAssigned;

    @Override
    public String toString() {
        return super.toString() +
                "driverName: " + driverName +
                ", busNumber: " + busNumber  +
                ", routeAssigned:" + routeAssigned;
    }

    public BusManager(String vehicleId, String vehicleName, int capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned) {
        super(vehicleId, vehicleName, capacity, fuelType, location, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
    }

    @Override
    public void startVehicle() {
        System.out.println("Bus on route");

    }

    @Override
    public void stopVehicle() {
        System.out.println("Bus stopped");

    }

    @Override
    public void calculateFuelConsumption() {

    }

    @Override
    public void checkAvailability() {

    }

    @Override
    public void assignRoute() {

    }

    @Override
    public void updateLocation() {

    }

    @Override
    public void performMaintenanceCheck() {

    }

    @Override
    public void generateVehicleReport() {

    }

    @Override
    public void trackLocation() {
        System.out.println("Bus's location is traceable");

    }

    @Override
    public void updateStatus() {
        System.out.println("The status of the bus updating...");

    }


    @Override
    public void bookSeat() {

    }

    @Override
    public void cancelBooking() {

    }

    @Override
    public void calculateFare() {

    }
}




















//    public BusManager(String vehicleId, String vehicleName, String capacity, String fuelType, String location, String status, String driverName, String busNumber, String routeAssigned) {
//        super(vehicleId, vehicleName, capacity, fuelType, location, status);
//        DriverName = driverName;
//        BusNumber = busNumber;
//        RouteAssigned = routeAssigned;
//    }
//
//    public BusManager() {
//    }
//
//    public String getDriverName() {
//
//        return DriverName;
//    }
//
//    public void setDriverName(String driverName) {
//
//        DriverName = driverName;
//    }
//
//    public String getBusNumber() {
//
//        return BusNumber;
//    }
//
//    public void setBusNumber(String busNumber) {
//        if (busNumber.startsWith("RW")) {
//            BusNumber = busNumber;
//        } else {
//            System.out.println("Wrong bus number");
//        }
//    }
//
//    public String getRouteAssigned() {
//
//        return RouteAssigned;
//    }
//
//    public void setRouteAssigned(String routeAssigned) {
//
//        RouteAssigned = routeAssigned;
//    }
//
//    @Override
//    public void Bookseat() {
//
//    }
//
//    @Override
//    public void CancelBooking() {
//
//    }
//
//    @Override
//    public void CalculateFare() {
//
//    }
//
//    @Override
//    public void TrackLocation() {
//
//    }
//
//    @Override
//    public void UpdateStatus() {
//
//    }
//
//}


