package org.example.rider.services;

import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.RiderRepo;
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
public class CustomerServiceImplTest {
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private CustomerServiceInterface customerServiceInterface;
    @Autowired
    private RiderRepo riderRepo;
    @Autowired
    private WalletRepo walletRepo;
    @Autowired
    private RiderServiceInterface riderServiceInterface;
    @Autowired
    private WalletServiceInterface walletServiceInterface;

    @BeforeEach
    public void setUp() {
        customerRepo.deleteAll();
    }
    @BeforeEach
    public void set() {
        riderRepo.deleteAll();
    }
    @BeforeEach
    public void up() {
        walletRepo.deleteAll();
    }
    @Test
    public void testThatCustomerCanRegister() {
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
    }
    @Test
    public void testThatCustomerCanLogin() {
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
    }
    @Test
    public void testThatCustomerCanOrderForARide(){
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

        OrderForARideRequest orderForARideRequest = new OrderForARideRequest();
        orderForARideRequest.setId(registerCustomerResponse.getId());
        orderForARideRequest.setFirstName("John");
        orderForARideRequest.setLastName("Doe");
        orderForARideRequest.setAddress("pako");
        orderForARideRequest.setPhone("08009876543");
        orderForARideRequest.setDestination("highLand");
        OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
        assertThat(orderForARideResponse.getMessage()).isEqualTo("Ordered For A Ride Was successful");
    }
    @Test
    public void testThatCustomerCanCancelRide(){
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

        RegisterRiderRequest registerRiderRequest = new RegisterRiderRequest();
        registerRiderRequest.setFirstName("Rider");
        registerRiderRequest.setLastName("Test");
        registerRiderRequest.setEmail("rider@test.com");
        registerRiderRequest.setPassword("password");
        registerRiderRequest.setAddress("Yaba");
        registerRiderRequest.setPhone("09087654321");
        registerRiderRequest.setGender("Male");
        registerRiderRequest.setExperience(3);
        registerRiderRequest.setAge(20);
        RegisterRiderResponse registerRiderResponse = riderServiceInterface.registerRiderResponse(registerRiderRequest);
        assertThat(registerRiderResponse.getMessage()).isEqualTo("Rider Successfully Accepted");

        LogInRiderRequest logInRiderRequest = new LogInRiderRequest();
        logInRiderRequest.setRiderId(registerRiderResponse.getId());
        logInRiderRequest.setEmail("rider@test.com");
        logInRiderRequest.setPassword("password");
        LogInRiderResponse logInRiderResponse = riderServiceInterface.logInRiderResponse(logInRiderRequest);
        assertThat(logInRiderResponse.getMessage()).isEqualTo("Rider Successfully Logged In");


        OrderForARideRequest orderForARideRequest = new OrderForARideRequest();
        orderForARideRequest.setId(registerCustomerResponse.getId());
        orderForARideRequest.setFirstName("John");
        orderForARideRequest.setLastName("Doe");
        orderForARideRequest.setAddress("pako");
        orderForARideRequest.setPhone("08009876543");
        orderForARideRequest.setDestination("highLand");
        OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
        assertThat(orderForARideResponse.getMessage()).isEqualTo("Ordered For A Ride Was successful");

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

        CancelRideRequest cancelRideRequest = new CancelRideRequest();
        cancelRideRequest.setId(logInCustomerResponse.getId());
        cancelRideRequest.setRiderId(logInRiderResponse.getId());
        cancelRideRequest.setPrice(200.00);
        CancelRideResponse cancelRideResponse = customerServiceInterface.cancelRideResponse(cancelRideRequest);
        assertThat(cancelRideResponse.getMessage()).isEqualTo("Customer Cancelled Ride");
    }

    @Test
    public void testThatCustomerCanPayForTheRide () {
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

        RegisterRiderRequest registerRiderRequest = new RegisterRiderRequest();
        registerRiderRequest.setFirstName("Rider");
        registerRiderRequest.setLastName("Test");
        registerRiderRequest.setEmail("rider@test.com");
        registerRiderRequest.setPassword("password");
        registerRiderRequest.setAddress("Yaba");
        registerRiderRequest.setPhone("09087654321");
        registerRiderRequest.setGender("Male");
        registerRiderRequest.setExperience(3);
        registerRiderRequest.setAge(20);
        RegisterRiderResponse registerRiderResponse = riderServiceInterface.registerRiderResponse(registerRiderRequest);
        assertThat(registerRiderResponse.getMessage()).isEqualTo("Rider Successfully Accepted");

        LogInRiderRequest logInRiderRequest = new LogInRiderRequest();
        logInRiderRequest.setRiderId(registerRiderResponse.getId());
        logInRiderRequest.setEmail("rider@test.com");
        logInRiderRequest.setPassword("password");
        LogInRiderResponse logInRiderResponse = riderServiceInterface.logInRiderResponse(logInRiderRequest);
        assertThat(logInRiderResponse.getMessage()).isEqualTo("Rider Successfully Logged In");


        OrderForARideRequest orderForARideRequest = new OrderForARideRequest();
        orderForARideRequest.setId(registerCustomerResponse.getId());
        orderForARideRequest.setFirstName("John");
        orderForARideRequest.setLastName("Doe");
        orderForARideRequest.setAddress("pako");
        orderForARideRequest.setPhone("08009876543");
        orderForARideRequest.setDestination("highLand");
        OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
        assertThat(orderForARideResponse.getMessage()).isEqualTo("Ordered For A Ride Was successful");

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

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
        transferMoneyToWalletRequest.setAmount(10000.00);
        transferMoneyToWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyToWalletRequest.setBankAccountNumber("9012345612");
        transferMoneyToWalletRequest.setBankName("Opay");
        transferMoneyToWalletRequest.setPin("1222");
        TransferMoneyToWalletResponse transferMoneyToWalletResponse = walletServiceInterface.transferMoneyToWalletResponse(transferMoneyToWalletRequest);
        assertThat(transferMoneyToWalletResponse.getBankBalance()).isEqualTo(10000.00);

        CheckBalanceRequest checkBalanceRequest = new CheckBalanceRequest();
        checkBalanceRequest.setId(loginUserInWalletRequest.getId());
        checkBalanceRequest.setPassword("password");
        checkBalanceRequest.setAccountNumber("9059627188");
        CheckBalanceResponse checkBalanceResponse = walletServiceInterface.checkBalanceResponse(checkBalanceRequest);
        assertThat(checkBalanceResponse.getBalance()).isEqualTo(10000.00);

        PayForRideRequest payForRideRequest = new PayForRideRequest();
        payForRideRequest.setId(logInCustomerResponse.getId());
        payForRideRequest.setRiderId(logInRiderResponse.getId());
        payForRideRequest.setWalletId(loginUserInWalletRequest.getId());
        payForRideRequest.setPrice(1500.00);
        PayForRideResponse payForRideResponse = customerServiceInterface.payForRideResponse(payForRideRequest);
        assertThat(payForRideResponse.getMessage()).isEqualTo("Pay For Ride Was successful");
    }
    @Test
    public void testThatCustomerCanGiveFeedBacks (){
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

        RegisterRiderRequest registerRiderRequest = new RegisterRiderRequest();
        registerRiderRequest.setFirstName("Rider");
        registerRiderRequest.setLastName("Test");
        registerRiderRequest.setEmail("rider@test.com");
        registerRiderRequest.setPassword("password");
        registerRiderRequest.setAddress("Yaba");
        registerRiderRequest.setPhone("09087654321");
        registerRiderRequest.setGender("Male");
        registerRiderRequest.setExperience(3);
        registerRiderRequest.setAge(20);
        RegisterRiderResponse registerRiderResponse = riderServiceInterface.registerRiderResponse(registerRiderRequest);
        assertThat(registerRiderResponse.getMessage()).isEqualTo("Rider Successfully Accepted");

        LogInRiderRequest logInRiderRequest = new LogInRiderRequest();
        logInRiderRequest.setRiderId(registerRiderResponse.getId());
        logInRiderRequest.setEmail("rider@test.com");
        logInRiderRequest.setPassword("password");
        LogInRiderResponse logInRiderResponse = riderServiceInterface.logInRiderResponse(logInRiderRequest);
        assertThat(logInRiderResponse.getMessage()).isEqualTo("Rider Successfully Logged In");


        OrderForARideRequest orderForARideRequest = new OrderForARideRequest();
        orderForARideRequest.setId(registerCustomerResponse.getId());
        orderForARideRequest.setFirstName("John");
        orderForARideRequest.setLastName("Doe");
        orderForARideRequest.setAddress("pako");
        orderForARideRequest.setPhone("08009876543");
        orderForARideRequest.setDestination("highLand");
        OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
        assertThat(orderForARideResponse.getMessage()).isEqualTo("Ordered For A Ride Was successful");

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

        GiveFeedBacksRequest giveFeedBacksRequest = new GiveFeedBacksRequest();
        giveFeedBacksRequest.setId(logInCustomerResponse.getId());
        giveFeedBacksRequest.setFeedback("The Price Is Too Much");
        GiveFeedBacksResponse giveFeedBacksResponse = customerServiceInterface.giveFeedBacksResponse(giveFeedBacksRequest);
        assertThat(giveFeedBacksResponse.getMessage()).isEqualTo("Thanks For Your Feed Backs");
    }
    @Test
    public void testThatCustomerCanSendMoneyToRiderWithWallet() {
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

        RegisterRiderRequest registerRiderRequest = new RegisterRiderRequest();
        registerRiderRequest.setFirstName("Rider");
        registerRiderRequest.setLastName("Test");
        registerRiderRequest.setEmail("rider@test.com");
        registerRiderRequest.setPassword("password");
        registerRiderRequest.setAddress("Yaba");
        registerRiderRequest.setPhone("09087654321");
        registerRiderRequest.setGender("Male");
        registerRiderRequest.setExperience(3);
        registerRiderRequest.setAge(20);
        RegisterRiderResponse registerRiderResponse = riderServiceInterface.registerRiderResponse(registerRiderRequest);
        assertThat(registerRiderResponse.getMessage()).isEqualTo("Rider Successfully Accepted");

        LogInRiderRequest logInRiderRequest = new LogInRiderRequest();
        logInRiderRequest.setRiderId(registerRiderResponse.getId());
        logInRiderRequest.setEmail("rider@test.com");
        logInRiderRequest.setPassword("password");
        LogInRiderResponse logInRiderResponse = riderServiceInterface.logInRiderResponse(logInRiderRequest);
        assertThat(logInRiderResponse.getMessage()).isEqualTo("Rider Successfully Logged In");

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


        OrderForARideRequest orderForARideRequest = new OrderForARideRequest();
        orderForARideRequest.setId(registerCustomerResponse.getId());
        orderForARideRequest.setFirstName("John");
        orderForARideRequest.setLastName("Doe");
        orderForARideRequest.setAddress("pako");
        orderForARideRequest.setPhone("08009876543");
        orderForARideRequest.setDestination("highLand");
        OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
        assertThat(orderForARideResponse.getMessage()).isEqualTo("Ordered For A Ride Was successful");

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

        TransferMoneyToWalletRequest transferMoneyToWalletRequest = new TransferMoneyToWalletRequest();
        transferMoneyToWalletRequest.setId(loginUserInWalletRequest.getId());
        transferMoneyToWalletRequest.setPassword("password");
        transferMoneyToWalletRequest.setBankBalance(20000.00);
        transferMoneyToWalletRequest.setAmount(10000.00);
        transferMoneyToWalletRequest.setAccountNumber(registerUserInWalletResponse.getAccountNumber());
        transferMoneyToWalletRequest.setBankAccountNumber("9012345612");
        transferMoneyToWalletRequest.setBankName("Opay");
        transferMoneyToWalletRequest.setPin("1222");
        TransferMoneyToWalletResponse transferMoneyToWalletResponse = walletServiceInterface.transferMoneyToWalletResponse(transferMoneyToWalletRequest);
        assertThat(transferMoneyToWalletResponse.getBankBalance()).isEqualTo(10000.00);

        PayForRideRequest payForRideRequest = new PayForRideRequest();
        payForRideRequest.setId(logInCustomerResponse.getId());
        payForRideRequest.setRiderId(logInRiderResponse.getId());
        payForRideRequest.setWalletId(loginUserInWalletRequest.getId());
        payForRideRequest.setPrice(1500);
        PayForRideResponse payForRideResponse = customerServiceInterface.payForRideResponse(payForRideRequest);
//        assertThat(payForRideResponse.getMessage()).isEqualTo("Pay For Ride Was successful");
        assertThat(payForRideResponse.getBalance()).isEqualTo(8500);
    }
}