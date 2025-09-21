package org.carParking.Controller;

import org.carParking.Model.Floor;
import org.carParking.Services.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/car-manager")
public class ManagerController {
    @Autowired
    private ManagerService managerService;

    //    create floor
    @PostMapping("/create-floor")
    public ResponseEntity<Floor> createFloor(@RequestBody Floor floor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(managerService.createFloor(floor));
    }
    @GetMapping("/floors")
    public ResponseEntity<List<Floor>> getAllFloors(){
        return ResponseEntity.ok(managerService.getAllFloors());
    }

}
