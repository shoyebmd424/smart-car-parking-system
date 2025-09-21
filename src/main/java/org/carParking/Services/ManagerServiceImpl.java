package org.carParking.Services;

import org.carParking.Model.Floor;
import org.carParking.Model.ParkingSlot;
import org.carParking.Repository.FloorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService{
    @Autowired
    private FloorRepository floorRepository;

    @Override
    public Floor createFloor(Floor floor) {
        if (floor.getParkingSlots() != null) {
            for (ParkingSlot slot : floor.getParkingSlots()) {
                slot.setFloor(floor);
            }
        }
        return floorRepository.save(floor);
    }

    @Override
    public List<Floor> getAllFloors() {
        return floorRepository.findAll();
    }
}
