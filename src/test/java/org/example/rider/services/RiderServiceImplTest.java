package org.example.rider.services;

import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.RiderRepo;
import org.example.rider.data.repositories.WalletRepo;
import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;
import org.example.rider.exceptions.NoOrderWasMadeException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
public class RiderServiceImplTest {
    @Autowired
    private RiderRepo riderRepo;
    @Autowired
    private RiderServiceInterface riderServiceInterface;
    @Autowired
    private CustomerServiceInterface customerServiceInterface;
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private WalletRepo walletRepo;
    @Autowired
    private WalletServiceInterface walletServiceInterface;

    @BeforeEach
    public void up() {
        walletRepo.deleteAll();
    }
    @BeforeEach
    public void setUp() {
        riderRepo.deleteAll();
    }
    @BeforeEach
    public void set() {
        customerRepo.deleteAll();
    }

    @Test
    public void testThatRiderCanRegisterToApplyForRiderJob() {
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
    }
    @Test
    public void testThatRiderCanLogin() {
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
    }
    @Test
    public void testThatTheRiderCannotAcceptOrRejectOrderWhenTheCustomerHasNotOrdered() {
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

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(registerCustomerRequest.getAddress());
        assertThrows(NoOrderWasMadeException. class, ()-> riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest));
    }
    @Test
    public void testThatRiderCanAcceptOrderMadeByTheCustomer() {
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

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");
    }
    @Test
    public void testThatRiderCanRejectOrderMadeByTheCustomer() {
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

        RejectOrderFromCustomerRequest rejectOrderFromCustomerRequest = new RejectOrderFromCustomerRequest();
        rejectOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        rejectOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        rejectOrderFromCustomerRequest.setAddress("bariga");
        RejectOrderFromCustomerResponse rejectOrderFromCustomerResponse = riderServiceInterface.rejectOrderFromCustomerResponse(rejectOrderFromCustomerRequest);
        assertThat(rejectOrderFromCustomerResponse.getMessage()).isEqualTo("Order Rejected");
    }
    @Test
    public void testThatRiderCanTakeCustomerToTheirLocation() {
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

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

        TakeCustomerToTheirLocationRequest takeCustomerToTheirLocationRequest = new TakeCustomerToTheirLocationRequest();
        takeCustomerToTheirLocationRequest.setId(logInRiderResponse.getId());
        takeCustomerToTheirLocationRequest.setCustomerId(logInCustomerResponse.getId());
        takeCustomerToTheirLocationRequest.setAddress("pako");
        takeCustomerToTheirLocationRequest.setDestination("highLand");
        TakeCustomerTotheirLocationResponse takeCustomerTotheirLocationResponse = riderServiceInterface.takeCustomerTotheirLocationResponse(takeCustomerToTheirLocationRequest);
        assertThat(takeCustomerTotheirLocationResponse.getMessage()).isEqualTo("Customer Taken To Their Location");
    }
    @Test
    public void testThatPaymentAsBeenMade(){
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

        AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest = new AcceptOrderFromCustomerRequest();
        acceptOrderFromCustomerRequest.setId(logInRiderResponse.getId());
        acceptOrderFromCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        acceptOrderFromCustomerRequest.setAddress(orderForARideResponse.getAddress());
        acceptOrderFromCustomerRequest.setPrice(1500.00);
        AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderServiceInterface.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
        assertThat(acceptOrderFromCustomerResponse.getMessage()).isEqualTo("Order Accepted");

        TakeCustomerToTheirLocationRequest takeCustomerToTheirLocationRequest = new TakeCustomerToTheirLocationRequest();
        takeCustomerToTheirLocationRequest.setId(logInRiderResponse.getId());
        takeCustomerToTheirLocationRequest.setCustomerId(logInCustomerResponse.getId());
        takeCustomerToTheirLocationRequest.setAddress("pako");
        takeCustomerToTheirLocationRequest.setDestination("highLand");
        TakeCustomerTotheirLocationResponse takeCustomerTotheirLocationResponse = riderServiceInterface.takeCustomerTotheirLocationResponse(takeCustomerToTheirLocationRequest);
        assertThat(takeCustomerTotheirLocationResponse.getMessage()).isEqualTo("Customer Taken To Their Location");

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

        CheckIfPaymentHasBeenMadeByCustomerRequest checkIfPaymentHasBeenMadeByCustomerRequest = new CheckIfPaymentHasBeenMadeByCustomerRequest();
        checkIfPaymentHasBeenMadeByCustomerRequest.setId(logInRiderResponse.getId());
        checkIfPaymentHasBeenMadeByCustomerRequest.setCustomerId(logInCustomerResponse.getId());
        CheckIfPaymentHasBeenMadeByCustomerResponse checkIfPaymentHasBeenMadeByCustomerResponse = riderServiceInterface.checkIfPaymentHasBeenMadeByCustomerResponse(checkIfPaymentHasBeenMadeByCustomerRequest);
        assertThat(checkIfPaymentHasBeenMadeByCustomerResponse.getMessage()).isEqualTo("Payment Has Been Made");
    }
}