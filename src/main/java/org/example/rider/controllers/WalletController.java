package org.example.rider.controllers;

import org.example.rider.dtos.request.LoginUserInWalletRequest;
import org.example.rider.dtos.request.RegisterUserInWalletRequest;
import org.example.rider.dtos.responses.ApiResponse;
import org.example.rider.dtos.responses.LoginUserInWalletResponse;
import org.example.rider.dtos.responses.RegisterUserInWalletResponse;
import org.example.rider.services.WalletServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class WalletController {
    private final WalletServiceInterface walletServiceInterface;

    public WalletController(WalletServiceInterface walletServiceInterface) {
        this.walletServiceInterface = walletServiceInterface;
    }
    @PostMapping("register")
    public ResponseEntity<?> registerUserInWalletResponse(@RequestBody RegisterUserInWalletRequest registerUserInWalletRequest){
        try {
            RegisterUserInWalletResponse registerUserInWalletResponse = walletServiceInterface.registerUserInWalletResponse(registerUserInWalletRequest);
            return new  ResponseEntity<>(new ApiResponse(true,registerUserInWalletResponse), HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false,e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("login")
    public ResponseEntity<?> loginUserInWalletResponse(@RequestBody LoginUserInWalletRequest loginUserInWalletRequest){
        try {
            LoginUserInWalletResponse loginUserInWalletResponse = walletServiceInterface.loginUserInWalletResponse(loginUserInWalletRequest);
            return new ResponseEntity<>(new ApiResponse(true,loginUserInWalletResponse), HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false,e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
