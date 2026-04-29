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
public class TakeCustomerTotheirLocationResponse {
    private String message;
    @Id
    private Long id;
    private Long locationId;
}
