package org.carParking.Services;

import org.carParking.Model.Floor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ManagerService {
    Floor createFloor(Floor floor);

    List<Floor> getAllFloors();
}
