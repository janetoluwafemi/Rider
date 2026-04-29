package org.example.rider.data.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Rider {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String address;
    private int experience;
    private String gender;
    private int age;
    private double price;
    private Long locationId;
    private boolean arrivedToDestination;
    private String customerDestination;
    private double balance;
    @OneToMany
    private List<Customer> customerList;
}
