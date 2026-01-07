package com.codegnan.dto;

public class ParkingSlot {

    private int slotId;
    private String vehicleNo;
    private String ownerName;
    private String type;
    private double amount;

    public ParkingSlot() {}

    public ParkingSlot(int slotId, String vehicleNo, String ownerName,
                       String type, double amount) {
        this.slotId = slotId;
        this.vehicleNo = vehicleNo;
        this.ownerName = ownerName;
        this.type = type;
        this.amount = amount;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
