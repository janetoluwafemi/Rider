package org.example.rider.services;

import org.example.rider.data.models.Customer;
import org.example.rider.data.models.Rider;
import org.example.rider.data.models.Wallet;
import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.RiderRepo;
import org.example.rider.data.repositories.WalletRepo;
import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;
import org.example.rider.exceptions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerServiceInterface{
    @Autowired
    private RiderRepo riderRepo;
    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private WalletRepo walletRepo;
    @Autowired
    private WalletServiceImpl walletServiceImpl;

    @Override
    public RegisterCustomerResponse registerCustomerResponse(RegisterCustomerRequest registerCustomerRequest) {
        validateCustomer(registerCustomerRequest.getEmail());
        validateEmail(registerCustomerRequest.getEmail());
        validatePhoneNumber(registerCustomerRequest.getPhone());
        validatePassword(registerCustomerRequest.getPassword());
        Customer customer = new Customer();
        customer.setFirstName(registerCustomerRequest.getFirstName());
        customer.setLastName(registerCustomerRequest.getLastName());
        customer.setEmail(registerCustomerRequest.getEmail());
        customer.setPhone(registerCustomerRequest.getPhone());
        customer.setPassword(registerCustomerRequest.getPassword());
        customer.setAge(registerCustomerRequest.getAge());
        customer.setGender(registerCustomerRequest.getGender());
        customer.setAddress(registerCustomerRequest.getAddress());
        List<Customer> customerList = new ArrayList<>();
        customerList.add(customer);
        customerRepo.save(customer);
        RegisterCustomerResponse registerCustomerResponse = new RegisterCustomerResponse();
        registerCustomerResponse.setId(customer.getId());
        registerCustomerResponse.setMessage("Customer registered successfully");
        return registerCustomerResponse;
    }

    private void validatePassword(String password) {
        if (password.length() < 6) {
            throw new InvalidPasswordException("Invalid password");
        }
    }

    private void validatePhoneNumber(String phone) {
        if (phone.length() != 11) {
            throw new InvalidPhoneNumberException("Invalid phone number");
        }
    }

    private void validateEmail(String email) {
        Optional<Customer> customer = customerRepo.findCustomerByEmail(email);
        if (customer.isPresent()) {
            throw new CustomerAlreadyExistsException("Customer Already Exists");
        }
    }

    private void validateCustomer(String email) {
        int counter = 0;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                counter++;
            }
        }
        if (counter != 1) {
            throw new InvalidEmailException("Invalid Email");
        }
    }

    @Override
    public LogInCustomerResponse logInCustomerResponse(LogInCustomerRequest logInCustomerRequest) {
        Customer customer = customerRepo.findCustomerByEmail(logInCustomerRequest.getEmail())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        customer.setPassword(logInCustomerRequest.getPassword());
        customerRepo.save(customer);
        LogInCustomerResponse logInCustomerResponse = new LogInCustomerResponse();
        logInCustomerResponse.setId(customer.getId());
        logInCustomerResponse.setMessage("Customer logged in successfully");
        return logInCustomerResponse;
    }

    @Override
    public OrderForARideResponse orderForARideResponse(OrderForARideRequest orderForARideRequest) {
        Customer customer = customerRepo.findCustomerById(orderForARideRequest.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        customer.setFirstName(orderForARideRequest.getFirstName());
        customer.setLastName(orderForARideRequest.getLastName());
        customer.setPhone(orderForARideRequest.getPhone());
        customer.setAddress(orderForARideRequest.getAddress());
        customer.setDestination(orderForARideRequest.getDestination());
        customer.setMadeOrder(true);
        customerRepo.save(customer);
        OrderForARideResponse orderForARideResponse = new OrderForARideResponse();
        orderForARideRequest.setId(customer.getId());
        orderForARideResponse.setAddress(customer.getAddress());
        orderForARideRequest.setDestination(customer.getDestination());
        orderForARideResponse.setMessage("Ordered For A Ride Was successful");
        return orderForARideResponse;
    }

    @Override
    public CancelRideResponse cancelRideResponse(CancelRideRequest cancelRideRequest) {
        Customer customer = customerRepo.findCustomerById(cancelRideRequest.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        Rider rider = riderRepo.findRiderById(cancelRideRequest.getRiderId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        if(rider.getPrice()!=cancelRideRequest.getPrice()){
            customerRepo.save(customer);
            CancelRideResponse cancelRideResponse = new CancelRideResponse();
            cancelRideResponse.setId(customer.getId());
            cancelRideResponse.setMessage("Customer Cancelled Ride");
            return cancelRideResponse;
        }
        throw new CustomerNotFoundException("Customer Agreed To Pay");
    }

    @Override
    public PayForRideResponse payForRideResponse(PayForRideRequest payForRideRequest) {
        Customer customer = customerRepo.findCustomerById(payForRideRequest.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        Rider rider = riderRepo.findRiderById(payForRideRequest.getRiderId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        Wallet wallet = walletRepo.findWalletById(payForRideRequest.getWalletId())
                .orElseThrow(() -> new WalletCustomerNotFoundException("Wallet Customer Not Found"));
        if(rider.getPrice()==payForRideRequest.getPrice()) {
            if (wallet.getBalance() > rider.getPrice()) {
                double balance = wallet.getBalance() - payForRideRequest.getPrice();
                double riderBalance = payForRideRequest.getPrice() + rider.getBalance();
                wallet.setBalance(balance);
                wallet.setRiderBalance(riderBalance);
                customer.setMadePayment(true);
                walletRepo.save(wallet);
                customerRepo.save(customer);
                PayForRideResponse payForRideResponse = new PayForRideResponse();
                payForRideResponse.setBalance(wallet.getBalance());
                payForRideResponse.setId(customer.getId());
                payForRideResponse.setMessage("Pay For Ride Was successful");
                return payForRideResponse;
            }
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        throw new WrongAmountException("Wrong Amount");
    }

    @Override
    public GiveFeedBacksResponse giveFeedBacksResponse(GiveFeedBacksRequest giveFeedBacksRequest) {
        Customer customer = customerRepo.findCustomerById(giveFeedBacksRequest.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
            customer.setFeedback(giveFeedBacksRequest.getFeedback());
            customerRepo.save(customer);
            GiveFeedBacksResponse giveFeedBacksResponse = new GiveFeedBacksResponse();
            giveFeedBacksResponse.setId(customer.getId());
            giveFeedBacksResponse.setMessage("Thanks For Your Feed Backs");
            return giveFeedBacksResponse;
    }
}
