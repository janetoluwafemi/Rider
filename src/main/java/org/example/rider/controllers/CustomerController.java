package org.example.rider.controllers;

import org.example.rider.dtos.request.CancelRideRequest;
import org.example.rider.dtos.request.LogInCustomerRequest;
import org.example.rider.dtos.request.OrderForARideRequest;
import org.example.rider.dtos.request.RegisterCustomerRequest;
import org.example.rider.dtos.responses.*;
import org.example.rider.services.CustomerServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer/controller")
public class CustomerController {
    @Autowired
    private final CustomerServiceInterface customerServiceInterface;

    public CustomerController(CustomerServiceInterface customerServiceInterface) {
        this.customerServiceInterface = customerServiceInterface;
    }

    @PostMapping("register")
    public ResponseEntity<?> registerCustomerResponse(@RequestBody RegisterCustomerRequest registerCustomerRequest){
        try {
            RegisterCustomerResponse registerCustomerResponse = customerServiceInterface.registerCustomerResponse(registerCustomerRequest);
            return new ResponseEntity<>(new ApiResponse(true, registerCustomerResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("login")
    public ResponseEntity<?> logInCustomerResponse(@RequestBody LogInCustomerRequest logInCustomerRequest){
        try{
            LogInCustomerResponse logInCustomerResponse = customerServiceInterface.logInCustomerResponse(logInCustomerRequest);
            return new ResponseEntity<>(new ApiResponse(true, logInCustomerResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
  @PostMapping
    public ResponseEntity<?> orderForARideResponse(@RequestBody OrderForARideRequest orderForARideRequest){
        try{
            OrderForARideResponse orderForARideResponse = customerServiceInterface.orderForARideResponse(orderForARideRequest);
            return new ResponseEntity<>(new ApiResponse(true, orderForARideResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping
    public ResponseEntity<?> cancelRideResponse(@RequestBody CancelRideRequest cancelRideRequest){
        try {
            CancelRideResponse cancelRideResponse = customerServiceInterface.cancelRideResponse(cancelRideRequest);
            return new ResponseEntity<>(new ApiResponse(true, cancelRideResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
