package org.carParking.config;

import org.carParking.Enums.ParkingStatus;
import org.carParking.Enums.VehicleType;
import org.carParking.Model.Floor;
import org.carParking.Model.ParkingSlot;
import org.carParking.Repository.FloorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class RunConfiguration {
    @Bean
    public CommandLineRunner run(FloorRepository floorRepository) {
        return args -> {
            Floor floor = new Floor();
            floor.setLocation("SM 3");

            List<ParkingSlot> slots = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                ParkingSlot slot = new ParkingSlot();
                slot.setSpotType(VehicleType.Bikes);
                slot.setStatus(ParkingStatus.Available);
                slot.setFloor(floor);
                slots.add(slot);
            }

            floor.setParkingSlots(slots);
            floorRepository.save(floor);

            System.out.println("✅ Floor with 5 slots saved.");
        };
    }
}
