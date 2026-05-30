package barbershop.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String service;
    private String date;
    private String time;

    @Column(length = 1000)
    private String message;
    private String status = "Pending";

    
}