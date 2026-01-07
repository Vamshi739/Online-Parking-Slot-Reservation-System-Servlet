package com.codegnan.dao;

import java.util.List;
import com.codegnan.dto.ParkingSlot;

public interface ParkingSlotDao {

    String save(ParkingSlot slot);

    ParkingSlot findById(int slotId);

    String update(ParkingSlot slot);

    String delete(int slotId);

    List<ParkingSlot> findAll();
}
