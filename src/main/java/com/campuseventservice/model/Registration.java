
package com.campuseventservice.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;
    private String studentId;
    private String status; // REGISTERED or CANCELLED
    private LocalDateTime registeredAt;
}
