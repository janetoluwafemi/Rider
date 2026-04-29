package org.example.rider.dtos.request;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderForARideRequest {
    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private String destination;
    private boolean madeOrder;
}
