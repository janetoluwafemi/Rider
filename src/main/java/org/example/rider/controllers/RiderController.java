package org.example.rider.controllers;

import org.example.rider.dtos.request.AcceptOrderFromCustomerRequest;
import org.example.rider.dtos.request.LogInRiderRequest;
import org.example.rider.dtos.request.RegisterRiderRequest;
import org.example.rider.dtos.responses.AcceptOrderFromCustomerResponse;
import org.example.rider.dtos.responses.ApiResponse;
import org.example.rider.dtos.responses.LogInRiderResponse;
import org.example.rider.dtos.responses.RegisterRiderResponse;
import org.example.rider.services.RiderServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class RiderController {
    @Autowired
    private final RiderServiceInterface riderService;

    public RiderController(RiderServiceInterface riderService) {
        this.riderService = riderService;
    }
    @PostMapping("register")
    public ResponseEntity<?> registerRiderResponse(@RequestBody RegisterRiderRequest registerRiderRequest){
        try {
            RegisterRiderResponse registerRiderResponse = riderService.registerRiderResponse(registerRiderRequest);
            return new ResponseEntity<>(new ApiResponse(true, registerRiderResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("login")
    public ResponseEntity<?> logInRiderResponse(@RequestBody LogInRiderRequest logInRiderRequest){
        try {
            LogInRiderResponse logInRiderResponse = riderService.logInRiderResponse(logInRiderRequest);
            return new ResponseEntity<>(new ApiResponse(true, logInRiderResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("acceptOrder")
    public ResponseEntity<?> acceptOrderFromCustomerResponse(@RequestBody AcceptOrderFromCustomerRequest acceptOrderFromCustomerRequest){
        try {
            AcceptOrderFromCustomerResponse acceptOrderFromCustomerResponse = riderService.acceptOrderFromCustomerResponse(acceptOrderFromCustomerRequest);
            return new ResponseEntity<>(new ApiResponse(true, acceptOrderFromCustomerResponse), HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
