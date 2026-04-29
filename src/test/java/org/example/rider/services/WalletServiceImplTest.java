package org.example.rider.services;

import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.WalletRepo;
import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
public class WalletServiceImplTest {

    @Autowired
    private WalletServiceInterface walletServiceInterface;
    @Autowired
    private CustomerServiceInterface customerServiceInterface;
    @Autowired
    private WalletRepo walletRepo;
    @Autowired
    private CustomerRepo customerRepo;
    @BeforeEach
    public void setUp() {
        walletRepo.deleteAll();
    }
    @BeforeEach
    public void set() {
        customerRepo.deleteAll();
    }
    @Test
    public void testCustomerCanRegisterOnWallet() {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("2435");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");
    }
    @Test
    public void testCustomerCanLogInOnWallet() {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("3443");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");

        LoginUserInWalletRequest loginUserInWalletRequest = new LoginUserInWalletRequest();
        loginUserInWalletRequest.setId(registerUserInWalletResponse.getId());
        loginUserInWalletRequest.setEmail("john.doe@example.com");
        loginUserInWalletRequest.setPassword("password");
        LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
        assertThat(loginUserInWalletResponse.getMessage()).isEqualTo("Customer successfully loggedIn in Wallet");
    }
    @Test
    public void testThatCustomerCanLInkBankAccountToWallet() {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("3443");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");

        LoginUserInWalletRequest loginUserInWalletRequest = new LoginUserInWalletRequest();
        loginUserInWalletRequest.setId(registerUserInWalletResponse.getId());
        loginUserInWalletRequest.setEmail("john.doe@example.com");
        loginUserInWalletRequest.setPassword("password");
        LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
        assertThat(loginUserInWalletResponse.getMessage()).isEqualTo("Customer successfully loggedIn in Wallet");

        LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest = new LinkCustomerAccountToWalletRequest();
        linkCustomerAccountToWalletRequest.setId(loginUserInWalletRequest.getId());
        linkCustomerAccountToWalletRequest.setAccountName("Ifeoluwa Dorcas Oluwafemi");
        linkCustomerAccountToWalletRequest.setBankName("Opay");
        linkCustomerAccountToWalletRequest.setAccountNumber("9059627188");
        linkCustomerAccountToWalletRequest.setBankPassword("123456");
        linkCustomerAccountToWalletRequest.setBankPin("1222");
        linkCustomerAccountToWalletRequest.setFaceVerificationCode("Ifeoluwa Dorcas Oluwafemi");
        LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse = walletServiceInterface.linkCustomerAccountToWalletResponse(linkCustomerAccountToWalletRequest);
        assertThat(linkCustomerAccountToWalletResponse.getMessage()).isEqualTo("Bank Successfully linked to Customer's wallet Account");
    }
    @Test
    public void testThatCustomerCanTransferMoneyToWallet() {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("3443");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");

        LoginUserInWalletRequest loginUserInWalletRequest = new LoginUserInWalletRequest();
        loginUserInWalletRequest.setId(registerUserInWalletResponse.getId());
        loginUserInWalletRequest.setEmail("john.doe@example.com");
        loginUserInWalletRequest.setPassword("password");
        LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
        assertThat(loginUserInWalletResponse.getMessage()).isEqualTo("Customer successfully loggedIn in Wallet");

        LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest = new LinkCustomerAccountToWalletRequest();
        linkCustomerAccountToWalletRequest.setId(loginUserInWalletRequest.getId());
        linkCustomerAccountToWalletRequest.setAccountName("Ifeoluwa Dorcas Oluwafemi");
        linkCustomerAccountToWalletRequest.setBankName("Opay");
        linkCustomerAccountToWalletRequest.setAccountNumber("9059627188");
        linkCustomerAccountToWalletRequest.setBankPassword("123456");
        linkCustomerAccountToWalletRequest.setBankPin("1222");
        linkCustomerAccountToWalletRequest.setFaceVerificationCode("Ifeoluwa Dorcas Oluwafemi");
        LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse = walletServiceInterface.linkCustomerAccountToWalletResponse(linkCustomerAccountToWalletRequest);
        assertThat(linkCustomerAccountToWalletResponse.getMessage()).isEqualTo("Bank Successfully linked to Customer's wallet Account");

        TransferMoneyToWalletRequest transferMoneyToWalletRequest = new TransferMoneyToWalletRequest();
        transferMoneyToWalletRequest.setId(loginUserInWalletRequest.getId());
        transferMoneyToWalletRequest.setPassword("password");
        transferMoneyToWalletRequest.setBankBalance(20000.00);
        transferMoneyToWalletRequest.setAmount(1000.00);
        transferMoneyToWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyToWalletRequest.setBankAccountNumber("9012345612");
        transferMoneyToWalletRequest.setBankName("Opay");
        transferMoneyToWalletRequest.setPin("1222");
        TransferMoneyToWalletResponse transferMoneyToWalletResponse = walletServiceInterface.transferMoneyToWalletResponse(transferMoneyToWalletRequest);
        assertThat(transferMoneyToWalletResponse.getBankBalance()).isEqualTo(19000.00);
    }
    @Test
    public void testThatCustomerCanCheckBalanceInWallet() {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("3443");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");

        LoginUserInWalletRequest loginUserInWalletRequest = new LoginUserInWalletRequest();
        loginUserInWalletRequest.setId(registerUserInWalletResponse.getId());
        loginUserInWalletRequest.setEmail("john.doe@example.com");
        loginUserInWalletRequest.setPassword("password");
        LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
        assertThat(loginUserInWalletResponse.getMessage()).isEqualTo("Customer successfully loggedIn in Wallet");

        LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest = new LinkCustomerAccountToWalletRequest();
        linkCustomerAccountToWalletRequest.setId(loginUserInWalletRequest.getId());
        linkCustomerAccountToWalletRequest.setAccountName("Ifeoluwa Dorcas Oluwafemi");
        linkCustomerAccountToWalletRequest.setBankName("Opay");
        linkCustomerAccountToWalletRequest.setAccountNumber("9059627188");
        linkCustomerAccountToWalletRequest.setBankPassword("123456");
        linkCustomerAccountToWalletRequest.setBankPin("1222");
        linkCustomerAccountToWalletRequest.setFaceVerificationCode("Ifeoluwa Dorcas Oluwafemi");
        LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse = walletServiceInterface.linkCustomerAccountToWalletResponse(linkCustomerAccountToWalletRequest);
        assertThat(linkCustomerAccountToWalletResponse.getMessage()).isEqualTo("Bank Successfully linked to Customer's wallet Account");

        TransferMoneyToWalletRequest transferMoneyToWalletRequest = new TransferMoneyToWalletRequest();
        transferMoneyToWalletRequest.setId(loginUserInWalletRequest.getId());
        transferMoneyToWalletRequest.setPassword("password");
        transferMoneyToWalletRequest.setBankBalance(20000.00);
        transferMoneyToWalletRequest.setAmount(1000.00);
        transferMoneyToWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyToWalletRequest.setBankAccountNumber("9012345612");
        transferMoneyToWalletRequest.setBankName("Opay");
        transferMoneyToWalletRequest.setPin("1222");
        TransferMoneyToWalletResponse transferMoneyToWalletResponse = walletServiceInterface.transferMoneyToWalletResponse(transferMoneyToWalletRequest);
        assertThat(transferMoneyToWalletResponse.getBankBalance()).isEqualTo(19000.00);

        CheckBalanceRequest checkBalanceRequest = new CheckBalanceRequest();
        checkBalanceRequest.setId(loginUserInWalletRequest.getId());
        checkBalanceRequest.setPassword("password");
        checkBalanceRequest.setAccountNumber("9059627188");
        CheckBalanceResponse checkBalanceResponse = walletServiceInterface.checkBalanceResponse(checkBalanceRequest);
        assertThat(checkBalanceResponse.getBalance()).isEqualTo(1000.00);
//        assertThat(checkBalanceResponse.getMessage()).isEqualTo("Bank Successfully checked Balance");
    }
    @Test
    public void testThatCustomerCanSendMoneyFromWalletToAnotherAccount()    {
        RegisterCustomerRequest registerCustomerRequest = new RegisterCustomerRequest();
        registerCustomerRequest.setFirstName("John");
        registerCustomerRequest.setLastName("Doe");
        registerCustomerRequest.setEmail("john.doe@example.com");
        registerCustomerRequest.setPassword("password");
        registerCustomerRequest.setAge(20);
        registerCustomerRequest.setGender("Male");
        registerCustomerRequest.setPhone("08009876543");
        registerCustomerRequest.setAddress("pako");
        RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
        assertThat(registerCustomerResponse.getMessage()).isEqualTo("Customer registered successfully");

        LogInCustomerRequest logInCustomerRequest = new LogInCustomerRequest();
        logInCustomerRequest.setEmail("john.doe@example.com");
        logInCustomerRequest.setPassword("password");
        LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
        assertThat(logInCustomerResponse.getMessage()).isEqualTo("Customer logged in successfully");

        RegisterUserInWalletRequest registerUserInWalletRequest = new RegisterUserInWalletRequest();
        registerUserInWalletRequest.setId(registerCustomerResponse.getId());
        registerUserInWalletRequest.setFirstName("John");
        registerUserInWalletRequest.setLastName("Doe");
        registerUserInWalletRequest.setGender("Male");
        registerUserInWalletRequest.setAge(20);
        registerUserInWalletRequest.setEmail("john.doe@example.com");
        registerUserInWalletRequest.setPassword("password");
        registerUserInWalletRequest.setPhone("08009876543");
        registerUserInWalletRequest.setCurrency("Naira");
        registerUserInWalletRequest.setPin("3443");
        RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
        assertThat(registerUserInWalletResponse.getMessage()).isEqualTo("Successfully registered user in wallet");

        LoginUserInWalletRequest loginUserInWalletRequest = new LoginUserInWalletRequest();
        loginUserInWalletRequest.setId(registerUserInWalletResponse.getId());
        loginUserInWalletRequest.setEmail("john.doe@example.com");
        loginUserInWalletRequest.setPassword("password");
        LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
        assertThat(loginUserInWalletResponse.getMessage()).isEqualTo("Customer successfully loggedIn in Wallet");

        LinkCustomerAccountToWalletRequest linkCustomerAccountToWalletRequest = new LinkCustomerAccountToWalletRequest();
        linkCustomerAccountToWalletRequest.setId(loginUserInWalletRequest.getId());
        linkCustomerAccountToWalletRequest.setAccountName("Ifeoluwa Dorcas Oluwafemi");
        linkCustomerAccountToWalletRequest.setBankName("Opay");
        linkCustomerAccountToWalletRequest.setAccountNumber("9059627188");
        linkCustomerAccountToWalletRequest.setBankPassword("123456");
        linkCustomerAccountToWalletRequest.setBankPin("1222");
        linkCustomerAccountToWalletRequest.setFaceVerificationCode("Ifeoluwa Dorcas Oluwafemi");
        LinkCustomerAccountToWalletResponse linkCustomerAccountToWalletResponse = walletServiceInterface.linkCustomerAccountToWalletResponse(linkCustomerAccountToWalletRequest);
        assertThat(linkCustomerAccountToWalletResponse.getMessage()).isEqualTo("Bank Successfully linked to Customer's wallet Account");

        TransferMoneyToWalletRequest transferMoneyToWalletRequest = new TransferMoneyToWalletRequest();
        transferMoneyToWalletRequest.setId(loginUserInWalletRequest.getId());
        transferMoneyToWalletRequest.setPassword("password");
        transferMoneyToWalletRequest.setBankBalance(20000.00);
        transferMoneyToWalletRequest.setAmount(1000.00);
        transferMoneyToWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyToWalletRequest.setBankAccountNumber("9012345612");
        transferMoneyToWalletRequest.setBankName("Opay");
        transferMoneyToWalletRequest.setPin("1222");
        TransferMoneyToWalletResponse transferMoneyToWalletResponse = walletServiceInterface.transferMoneyToWalletResponse(transferMoneyToWalletRequest);
        assertThat(transferMoneyToWalletResponse.getBankBalance()).isEqualTo(19000.00);

        CheckBalanceRequest checkBalanceRequest = new CheckBalanceRequest();
        checkBalanceRequest.setId(loginUserInWalletRequest.getId());
        checkBalanceRequest.setPassword("password");
        checkBalanceRequest.setAccountNumber("9059627188");
        CheckBalanceResponse checkBalanceResponse = walletServiceInterface.checkBalanceResponse(checkBalanceRequest);
        assertThat(checkBalanceResponse.getBalance()).isEqualTo(1000.00);

        TransferMoneyFromWalletRequest transferMoneyFromWalletRequest = new TransferMoneyFromWalletRequest();
        transferMoneyFromWalletRequest.setId(loginUserInWalletRequest.getId());
        transferMoneyFromWalletRequest.setPassword("password");
        transferMoneyFromWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyFromWalletRequest.setAmount(500.00);
        transferMoneyFromWalletRequest.setPin("3443");
        transferMoneyFromWalletRequest.setSenderAccountNumber("8009812332");
        transferMoneyFromWalletRequest.setSenderBankName("Opay");
        TransferMoneyFromWalletResponse transferMoneyFromWalletResponse = walletServiceInterface.transferMoneyFromWalletResponse(transferMoneyFromWalletRequest);
        assertThat(transferMoneyFromWalletResponse.getBalance()).isEqualTo(500.00);
    }
}