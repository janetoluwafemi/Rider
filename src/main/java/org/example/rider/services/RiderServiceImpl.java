package org.example.rider.services;

import org.example.rider.data.models.Customer;
import org.example.rider.data.models.Rider;
import org.example.rider.data.repositories.CustomerRepo;
import org.example.rider.data.repositories.RiderRepo;
import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;
import org.example.rider.exceptions.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RiderServiceImpl implements RiderServiceInterface{
    @Autowired
    private RiderRepo riderRepo;
    @Autowired
    private CustomerRepo customerRepo;
    @Override
    public RegisterRiderResponse registerRiderResponse(RegisterRiderRequest registerRiderRequest) {
        validateRider(registerRiderRequest.getEmail());
        validateEmail(registerRiderRequest.getEmail());
        validatePassword(registerRiderRequest.getPassword());
        validatePhoneNumber(registerRiderRequest.getPhone());
        Rider rider = new Rider();
        rider.setEmail(registerRiderRequest.getEmail());
        rider.setFirstName(registerRiderRequest.getFirstName());
        rider.setLastName(registerRiderRequest.getLastName());
        rider.setAddress(registerRiderRequest.getAddress());
        rider.setGender(registerRiderRequest.getGender());
        rider.setPassword(registerRiderRequest.getPassword());
        rider.setAge(registerRiderRequest.getAge());
        rider.setPhone(registerRiderRequest.getPhone());
        rider.setExperience(registerRiderRequest.getExperience());
        if(registerRiderRequest.getExperience()>=3){
            if(registerRiderRequest.getAge()>=20){
                List<Rider> riderList = new ArrayList<>();
                riderList.add(rider);
                riderRepo.save(rider);
                RegisterRiderResponse registerRiderResponse = new RegisterRiderResponse();
                registerRiderResponse.setId(rider.getId());
                registerRiderResponse.setMessage("Rider Successfully Accepted");
                return registerRiderResponse;
            }
            throw new TooYoungToDriveACustomerException("Too Young To Drive A Customer");
        }
        throw new OnlyThreeYearsExperiencedRiderAreAcceptedException("Only Three Years Experienced Rider Are Accepted");
    }

    private void validatePhoneNumber(String phone) {
        if (phone.length()!=11){
            throw new InvalidPhoneNumberException("Phone number is not valid");
        }
    }

    private void validatePassword(String password) {
        if (password.length() < 6) {
            throw new InvalidPasswordException("Invalid Password");
        }
    }

    private void validateEmail(String email) {
        int counter = 0;
        for(int count = 0; count < email.length(); count++) {
            if(email.charAt(count)=='@'){
                counter++;
            }
        }
        if(counter!=1){
            throw new InvalidEmailException("Invalid Email");
        }
    }

    private void validateRider(String email) {
        Optional<Rider> rider = riderRepo.findRiderByEmail(email);
        if (rider.isPresent()) {
            throw new RiderAlreadyExistsException("Rider Already Exists");
        }
    }
    @Override
    public LogInRiderResponse logInRiderResponse(LogInRiderRequest logInRiderRequest) {
        Rider rider = riderRepo.findRiderById(logInRiderRequest.getRiderId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        rider.setPassword(logInRiderRequest.getPassword());
        rider.setEmail(logInRiderRequest.getEmail());
        riderRepo.save(rider);
        LogInRiderResponse logInRiderResponse = new LogInRiderResponse();
        logInRiderResponse.setId(rider.getId());
        logInRiderResponse.setMessage("Rider Successfully Logged In");
        return logInRiderResponse;
    }

    @Override
    public AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse(AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest) {
        Rider rider = riderRepo.findRiderById(acceptOrderFromCustomerRequest.getId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        Customer customer = customerRepo.findCustomerById(acceptOrderFromCustomerRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        if(customer.isMadeOrder()){
            if(customer.getAddress().equalsIgnoreCase(acceptOrderFromCustomerRequest.getAddress())){
                rider.setPrice(acceptOrderFromCustomerRequest.getPrice());
                riderRepo.save(rider);
                AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = new AcceptOrderFromCustomerResponse();
                acceptOrderFromCustomerResponse.setId(rider.getId());
                acceptOrderFromCustomerResponse.setPrice(rider.getPrice());
                acceptOrderFromCustomerResponse.setMessage("Order Accepted");
                return acceptOrderFromCustomerResponse;
            }
            throw new RiderNotAvailableException("Rider Not Available");
        }
        throw new NoOrderWasMadeException("No Order Was Made");
    }

    @Override
    public RejectOrderFromCustomerResponse rejectOrderFromCustomerResponse(RejectOrderFromCustomerRequest rejectOrderFromCustomerRequest) {
        Rider rider = riderRepo.findRiderById(rejectOrderFromCustomerRequest.getId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        Customer customer = customerRepo.findCustomerById(rejectOrderFromCustomerRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        if(customer.isMadeOrder()){
            if (!customer.getAddress().equalsIgnoreCase(rejectOrderFromCustomerRequest.getAddress())){
                riderRepo.save(rider);
                RejectOrderFromCustomerResponse rejectOrderFromCustomerResponse = new RejectOrderFromCustomerResponse();
                rejectOrderFromCustomerResponse.setId(rider.getId());
                rejectOrderFromCustomerResponse.setMessage("Order Rejected");
                return rejectOrderFromCustomerResponse;
            }
            throw new IllegalArgumentException("Rider Is Nearby");
        }
        throw new NoOrderWasMadeException("No Order Was Made");
    }

    @Override
    public TakeCustomerTotheirLocationResponse takeCustomerTotheirLocationResponse(TakeCustomerToTheirLocationRequest takeCustomerTotheirLocationRequest) {
        Rider rider = riderRepo.findRiderById(takeCustomerTotheirLocationRequest.getId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        Customer customer = customerRepo.findCustomerById(takeCustomerTotheirLocationRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        if(customer.isMadeOrder()){
            if(customer.getAddress().equalsIgnoreCase(takeCustomerTotheirLocationRequest.getAddress())){
                if(takeCustomerTotheirLocationRequest.getDestination().equalsIgnoreCase(customer.getDestination())){
                    rider.setArrivedToDestination(true);
                    riderRepo.save(rider);
                    TakeCustomerTotheirLocationResponse takeCustomerTotheirLocationResponse =  new TakeCustomerTotheirLocationResponse();
                    takeCustomerTotheirLocationResponse.setLocationId(rider.getLocationId());
                    takeCustomerTotheirLocationResponse.setId(rider.getId());
                    takeCustomerTotheirLocationResponse.setMessage("Customer Taken To Their Location");
                    return takeCustomerTotheirLocationResponse;
                }
                throw new WrongDestinationException("Wrong Destination");
            }
            throw new RiderNotAvailableException("Rider Not Available");
        }
        throw new NoOrderWasMadeException("No Order Was Made");
    }

    @Override
    public CheckIfPaymentHasBeenMadeByCustomerResponse checkIfPaymentHasBeenMadeByCustomerResponse(CheckIfPaymentHasBeenMadeByCustomerRequest checkIfPaymentHasBeenMadeByCustomerRequest) {
        Rider rider = riderRepo.findRiderById(checkIfPaymentHasBeenMadeByCustomerRequest.getId())
                .orElseThrow(() -> new RiderNotFoundException("Rider Not Found"));
        Customer customer = customerRepo.findCustomerById(checkIfPaymentHasBeenMadeByCustomerRequest.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        if(customer.isMadePayment()){
            CheckIfPaymentHasBeenMadeByCustomerResponse checkIfPaymentHasBeenMadeByCustomerResponse = new CheckIfPaymentHasBeenMadeByCustomerResponse();
            checkIfPaymentHasBeenMadeByCustomerResponse.setId(rider.getId());
            checkIfPaymentHasBeenMadeByCustomerResponse.setMessage("Payment Has Been Made");
            return checkIfPaymentHasBeenMadeByCustomerResponse;
        }
        throw new PaymentHaveNotBeenMadeException("Payment Have Not Been Made");
    }
}
