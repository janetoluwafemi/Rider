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
public class TransferMoneyToWalletRequest {
    @Id
    private Long id;
    private String password;
    private String pin;
    private String accountNumber;
    private double amount;
    private String bankName;
    private String bankAccountNumber;
    private double bankBalance;
}
