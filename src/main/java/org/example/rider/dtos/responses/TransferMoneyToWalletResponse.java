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
public class TransferMoneyToWalletResponse {
    @Id
    private Long id;
    private String message;
    private double balance;
    private double bankBalance;
}
