package org.carParking.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.carParking.Enums.ParkingStatus;
import org.carParking.Enums.PaymentStatus;
import org.carParking.Enums.VehicleType;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParkingSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
    private VehicleType spotType;
    @ManyToOne
    @JoinColumn(name = "floor_Id")
    @JsonBackReference
    private Floor floor;
    private ParkingStatus status;
}

