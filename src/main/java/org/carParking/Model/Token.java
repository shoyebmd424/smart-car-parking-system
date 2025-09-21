package org.carParking.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.carParking.Enums.PaymentStatus;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Date entryTime;
    private Date exitTime;
    private PaymentStatus status;
    @OneToOne
    private ParkingSlot parkingSlot;
    @OneToOne
    private Payment payment;
    @OneToOne
    private Vehicle vehicle;
}

