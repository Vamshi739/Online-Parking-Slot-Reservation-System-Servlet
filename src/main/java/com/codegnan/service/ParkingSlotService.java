package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.ParkingSlot;

public interface ParkingSlotService {

    String addSlot(ParkingSlot slot);

    ParkingSlot getSlotById(int slotId);

    String updateSlot(ParkingSlot slot);

    String deleteSlot(int slotId);

    List<ParkingSlot> getAllSlots();
}
