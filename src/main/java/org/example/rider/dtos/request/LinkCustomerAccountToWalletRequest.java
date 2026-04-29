package org.example.rider.dtos.request;

import jakarta.persistence.Id;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LinkCustomerAccountToWalletRequest {
    @Id
    private Long id;
    private String accountName;
    private String accountNumber;
    private String bankName;
    private String bankPassword;
    private String bankPin;
    private String faceVerificationCode;
}
