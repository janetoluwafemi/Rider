package org.example.rider.services;

import org.example.rider.dtos.request.*;
import org.example.rider.dtos.responses.*;


public interface CustomerServiceInterface {
    RegisterCustomerResponse registerCustomerResponse(RegisterCustomerRequest registerCustomerRequest);
    LogInCustomerResponse logInCustomerResponse(LogInCustomerRequest logInCustomerRequest);
    OrderForARideResponse orderForARideResponse(OrderForARideRequest orderForARideRequest);
    CancelRideResponse cancelRideResponse(CancelRideRequest cancelRideRequest);
    PayForRideResponse payForRideResponse(PayForRideRequest payForRideRequest);
    GiveFeedBacksResponse giveFeedBacksResponse(GiveFeedBacksRequest giveFeedBacksRequest);
}
