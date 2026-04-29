package org.example.rider.dtos.request;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TakeCustomerToTheirLocationRequest {
    @Id
    private Long id;
    private Long customerId;
    private String address;
    private String destination;
}
