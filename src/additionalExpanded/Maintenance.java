package additionalExpanded;


import abstractPart.VehicleAbstract;

public class Maintenance {

    private String maintenanceId;
    private VehicleAbstract vehicle;
    private String maintenanceDate;
    private String description;


    public Maintenance(String maintenanceId, VehicleAbstract vehicle, String maintenanceDate, String description) {
        this.maintenanceId = maintenanceId;
        this.vehicle = vehicle;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
    }

    public Maintenance() {
    }

    @Override
    public String toString() {
        return "Maintenance{" +
                "maintenanceId='" + maintenanceId +
                ", vehicle=" + vehicle +
                ", maintenanceDate: " + maintenanceDate +
                ", description='" + description;
    }

    public void scheduleMaintenance() {
        System.out.println("Maintenance scheduled for vehicle.");
    }


}
