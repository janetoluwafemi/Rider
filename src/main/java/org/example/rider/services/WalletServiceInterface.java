package org.example.rider.services;

import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;

public interface WalletServiceInterface {
    RegisterUserInWalletResponse registerUserInWalletResponse(RegisterUserInWalletRequest registerUserInWalletRequest);
    LoginUserInWalletResponse loginUserInWalletResponse(LoginUserInWalletRequest loginUserInWalletRequest);
    LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse(LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest);
    TransferMoneyToWalletResponse transferMoneyToWalletResponse(TransferMoneyToWalletRequest transferMoneyToWalletRequest);
    CheckBalanceResponse checkBalanceResponse(CheckBalanceRequest checkBalanceRequest);
    TransferMoneyFromWalletResponse transferMoneyFromWalletResponse(TransferMoneyFromWalletRequest transferMoneyFromWalletRequest);
    RedrawMoneyFromWalletResponse redrawMoneyFromWalletResponse(RedrawMoneyFromWalletRequest redrawMoneyFromWalletRequest);
}