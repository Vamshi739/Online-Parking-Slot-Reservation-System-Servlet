package com.codegnan.dao;

import java.util.*;
import com.codegnan.dto.ParkingSlot;

public class ParkingSlotDaoImpl implements ParkingSlotDao {

    private static Map<Integer, ParkingSlot> db = new HashMap<>();

    @Override
    public String save(ParkingSlot slot) {
        if (db.containsKey(slot.getSlotId()))
            return "existed";
        db.put(slot.getSlotId(), slot);
        return "success";
    }

    @Override
    public ParkingSlot findById(int slotId) {
        return db.get(slotId);
    }

    @Override
    public String update(ParkingSlot slot) {
        if (!db.containsKey(slot.getSlotId()))
            return "failure";
        db.put(slot.getSlotId(), slot);
        return "success";
    }

    @Override
    public String delete(int slotId) {
        if (db.remove(slotId) == null)
            return "failure";
        return "success";
    }

    @Override
    public List<ParkingSlot> findAll() {
        return new ArrayList<>(db.values());
    }
}
