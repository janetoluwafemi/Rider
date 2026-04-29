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
public class TransferMoneyFromWalletRequest {
    @Id
    private Long id;
    private String password;
    private String pin;
    private String accountNumber;
    private double amount;
    private String senderBankName;
    private String senderAccountNumber;
}
