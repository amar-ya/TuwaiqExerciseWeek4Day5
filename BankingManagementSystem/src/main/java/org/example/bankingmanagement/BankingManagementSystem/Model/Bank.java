package org.example.bankingmanagement.BankingManagementSystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Bank
{
    private Integer id;
    private String name;
    private double balance;


}
