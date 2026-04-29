package org.example.rider.data.models;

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
@Entity
public class Wallet {
    @Id
    @GeneratedValue
    private Long id;
    private double amount;
    private String currency;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String address;
    private String gender;
    private int age;
    private String pin;
    private String bankPin;
    private String accountName;
    private String accountNumber;
    private String bankName;
    private String bankPassword;
    private String bankAccountNumber;
    private String faceVerificationCode;
    private double balance = 0.0;
    private double bankBalance;
    private double senderBalance;
    private double riderBalance;
    private boolean madeTransfer;
    private String senderBankName;
    private String senderAccountNumber;
}
