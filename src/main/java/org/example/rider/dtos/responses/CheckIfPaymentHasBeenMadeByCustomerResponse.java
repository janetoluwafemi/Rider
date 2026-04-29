package org.example.rider.dtos.responses;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CheckIfPaymentHasBeenMadeByCustomerResponse {
    @Id
    private Long id;
    private String message;
}
