package org.example.rider.services;

import org.example.rider.data.models.Customer;
import org.example.rider.data.models.Wallet;
import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.WalletRepo;
import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;
import org.example.rider.exceptions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl  implements WalletServiceInterface{
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private WalletRepo walletRepo;
    @Override
    public RegisterUserInWalletResponse registerUserInWalletResponse(RegisterUserInWalletRequest registerUserInWalletRequest) {
        Customer customer = customerRepo.findCustomerById(registerUserInWalletRequest.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
        Wallet wallet = new Wallet();
        wallet.setFirstName(registerUserInWalletRequest.getFirstName());
        wallet.setLastName(registerUserInWalletRequest.getLastName());
        wallet.setEmail(registerUserInWalletRequest.getEmail());
        wallet.setPassword(registerUserInWalletRequest.getPassword());
        wallet.setAge(registerUserInWalletRequest.getAge());
        wallet.setGender(registerUserInWalletRequest.getGender());
        wallet.setCurrency(registerUserInWalletRequest.getCurrency());
        wallet.setPin(registerUserInWalletRequest.getPin());
        if(wallet.getPin().length()==4){
            if(wallet.getAge()>=18){
                wallet.setAccountNumber(registerUserInWalletRequest.getPhone().substring(1));
                walletRepo.save(wallet);
                RegisterUserInWalletResponse registerUserInWalletResponse = new RegisterUserInWalletResponse();
                registerUserInWalletResponse.setId(wallet.getId());
                registerUserInWalletResponse.setAccountNumber(wallet.getAccountNumber());
                registerUserInWalletResponse.setMessage("Successfully registered user in wallet");
                return registerUserInWalletResponse;
            }
            throw new TooYoungToHaveAnAccountException("Too Young To Have An Account");
        }
        throw new InvalidBankPinException("Invalid Bank Pin");
    }

    @Override
    public LoginUserInWalletResponse loginUserInWalletResponse(LoginUserInWalletRequest loginUserInWalletRequest) {
        Wallet wallet = walletRepo.findWalletById(loginUserInWalletRequest.getId())
                .orElseThrow(()-> new WalletCustomerNotFoundException("Wallet Customer not found"));
        if(wallet.getPassword().equals(loginUserInWalletRequest.getPassword()) && wallet.getEmail().equals(loginUserInWalletRequest.getEmail())){
            walletRepo.save(wallet);
            LoginUserInWalletResponse loginUserInWalletResponse = new LoginUserInWalletResponse();
            loginUserInWalletResponse.setId(wallet.getId());
            loginUserInWalletResponse.setMessage("Customer successfully loggedIn in Wallet");
            return loginUserInWalletResponse;
        }
        throw new IncorrectPasswordOrEmailException("Incorrect Password Or Email");
    }
    @Override
    public LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse(LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest) {
        Wallet wallet = walletRepo.findWalletById(linkCustomerAccountToWalletRequest.getId())
                .orElseThrow(()-> new WalletCustomerNotFoundException("Wallet Customer not found"));
        wallet.setAccountName(linkCustomerAccountToWalletRequest.getAccountName());
        wallet.setBankAccountNumber(linkCustomerAccountToWalletRequest.getAccountNumber());
        wallet.setBankName(linkCustomerAccountToWalletRequest.getBankName());
        wallet.setBankPassword(linkCustomerAccountToWalletRequest.getBankPassword());
        wallet.setFaceVerificationCode(linkCustomerAccountToWalletRequest.getFaceVerificationCode());
        wallet.setBankPin(linkCustomerAccountToWalletRequest.getBankPin());
        if (wallet.getBankPin()!=null){
            if(wallet.getBankPin().length()==4){
                Wallet newWallet = walletRepo.save(wallet);
                LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse = new LinkCustomerAccountToWalletResponse();
                linkCustomerAccountToWalletResponse.setId(newWallet.getId());
                linkCustomerAccountToWalletResponse.setMessage("Bank Successfully linked to Customer's wallet Account");
                return linkCustomerAccountToWalletResponse;
            }
            throw new InvalidBankPinException("Invalid Bank Pin");
        }
        throw new IllegalArgumentException("null");
    }

    @Override
    public TransferMoneyToWalletResponse transferMoneyToWalletResponse(TransferMoneyToWalletRequest transferMoneyToWalletRequest) {
        Wallet wallet = walletRepo.findWalletById(transferMoneyToWalletRequest.getId())
                .orElseThrow(()-> new WalletCustomerNotFoundException("Wallet Customer not found"));
        wallet.setBankPassword(transferMoneyToWalletRequest.getPassword());
        if(wallet.getBankPassword().equals(transferMoneyToWalletRequest.getPassword())){
            if(transferMoneyToWalletRequest.getAccountNumber().equalsIgnoreCase(wallet.getAccountNumber())){
                wallet.setAmount(transferMoneyToWalletRequest.getAmount());
                wallet.setBankPin(transferMoneyToWalletRequest.getPin());
                wallet.setBankAccountNumber(transferMoneyToWalletRequest.getBankAccountNumber());
                wallet.setBankName(transferMoneyToWalletRequest.getBankName());
                double balance = transferMoneyToWalletRequest.getAmount() + wallet.getBalance();
                double bankBalance = transferMoneyToWalletRequest.getBankBalance() - transferMoneyToWalletRequest.getAmount();
                wallet.setBalance(balance);
                wallet.setBankBalance(bankBalance);
                wallet.setMadeTransfer(true);
                walletRepo.save(wallet);
                TransferMoneyToWalletResponse transferMoneyToWalletResponse = new TransferMoneyToWalletResponse();
                transferMoneyToWalletResponse.setId(wallet.getId());
                transferMoneyToWalletResponse.setBalance(wallet.getBalance());
                transferMoneyToWalletResponse.setBankBalance(wallet.getBankBalance());
                transferMoneyToWalletResponse.setMessage("Customer successfully transferred to Wallet");
                return transferMoneyToWalletResponse;
            }
            throw new IllegalArgumentException("Wrong Wallet Account");
        }
        throw new InvalidPasswordException("Wrong Password");
    }

    @Override
    public CheckBalanceResponse checkBalanceResponse(CheckBalanceRequest checkBalanceRequest) {
        Wallet wallet = walletRepo.findWalletById(checkBalanceRequest.getId())
                .orElseThrow(()-> new WalletCustomerNotFoundException("Wallet Customer not found"));
        if(wallet.getPassword().equals(checkBalanceRequest.getPassword())){
            wallet.setAccountNumber(checkBalanceRequest.getAccountNumber());
            if(wallet.isMadeTransfer()){
                CheckBalanceResponse checkBalanceResponse = new CheckBalanceResponse();
                checkBalanceResponse.setId(wallet.getId());
                checkBalanceResponse.setBalance(wallet.getBalance());
                checkBalanceResponse.setMessage("Customer Balance Is " + wallet.getBalance());
                return checkBalanceResponse;
            }
            throw new CustomerBalanceIsZeroException("Customer Balance Is Zero");
        }
        throw new InvalidPasswordException("Incorrect Password");
    }

    @Override
    public TransferMoneyFromWalletResponse transferMoneyFromWalletResponse(TransferMoneyFromWalletRequest transferMoneyFromWalletRequest) {
        Wallet wallet = walletRepo.findWalletById(transferMoneyFromWalletRequest.getId())
                .orElseThrow(()-> new WalletCustomerNotFoundException("Wallet Customer not found"));
        if(wallet.getPassword().equals(transferMoneyFromWalletRequest.getPassword())){
            if(wallet.getPin().equalsIgnoreCase(transferMoneyFromWalletRequest.getPin())){
                if (wallet.getAccountNumber().equalsIgnoreCase(transferMoneyFromWalletRequest.getAccountNumber())){
                    if(wallet.getBalance()!=0.0){
                        wallet.setSenderAccountNumber(transferMoneyFromWalletRequest.getAccountNumber());
                        wallet.setSenderBankName(transferMoneyFromWalletRequest.getSenderBankName());
                        wallet.setAmount(transferMoneyFromWalletRequest.getAmount());
                        if(wallet.getBalance()>transferMoneyFromWalletRequest.getAmount()){
                            double balance = wallet.getBalance() - transferMoneyFromWalletRequest.getAmount();
                            double senderBalance = transferMoneyFromWalletRequest.getAmount() + wallet.getSenderBalance();
                            wallet.setBalance(balance);
                            wallet.setBankBalance(senderBalance);
                            wallet.setMadeTransfer(true);
                            walletRepo.save(wallet);
                            TransferMoneyFromWalletResponse transferMoneyFromWalletResponse = new TransferMoneyFromWalletResponse();
                            transferMoneyFromWalletResponse.setId(wallet.getId());
                            transferMoneyFromWalletResponse.setBalance(wallet.getBalance());
                            transferMoneyFromWalletResponse.setMessage("Customer Balance Is " + wallet.getBalance());
                            return transferMoneyFromWalletResponse;
                        }
                        throw new InsufficientBalanceException("Insufficient Balance");
                    }
                    throw new CustomerBalanceIsZeroException("Customer Balance Is Zero");
                }
                throw new IncorrectAccountNumberException("IncorrectAccountNumber");
            }
            throw new InvalidBankPinException("Invalid Bank Pin");
        }
        throw new InvalidPasswordException("Wrong Password");
    }

    @Override
    public RedrawMoneyFromWalletResponse redrawMoneyFromWalletResponse(RedrawMoneyFromWalletRequest redrawMoneyFromWalletRequest) {
        return null;
    }
}
