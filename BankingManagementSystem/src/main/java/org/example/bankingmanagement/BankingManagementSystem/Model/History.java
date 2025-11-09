package org.example.bankingmanagement.BankingManagementSystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class History
{
    private Integer bankIndex;
    private String Type;
    private double amount;
}
