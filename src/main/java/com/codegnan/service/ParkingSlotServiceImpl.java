package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.ParkingSlotDao;
import com.codegnan.dao.ParkingSlotDaoImpl;
import com.codegnan.dto.ParkingSlot;

public class ParkingSlotServiceImpl implements ParkingSlotService {

    private ParkingSlotDao dao = new ParkingSlotDaoImpl();

    @Override
    public String addSlot(ParkingSlot slot) {
        return dao.save(slot);
    }

    @Override
    public ParkingSlot getSlotById(int slotId) {
        return dao.findById(slotId);
    }

    @Override
    public String updateSlot(ParkingSlot slot) {
        return dao.update(slot);
    }

    @Override
    public String deleteSlot(int slotId) {
        return dao.delete(slotId);
    }

    @Override
    public List<ParkingSlot> getAllSlots() {
        return dao.findAll();
    }
}
