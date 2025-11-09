package org.example.bankingmanagement.BankingManagementSystem.Controller;

import org.example.bankingmanagement.BankingManagementSystem.Api.BankApiResponse;
import org.example.bankingmanagement.BankingManagementSystem.Model.Bank;
import org.example.bankingmanagement.BankingManagementSystem.Model.History;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping(path = "/api/v1/bank")
public class BankController
{
    ArrayList<Bank> banks = new ArrayList<>();
    ArrayList<History> history = new ArrayList<>();

    public static double bankBalance = 10000.0;

    @GetMapping("/get")
    public ArrayList<Bank> getAllCustomers(){
        return banks;
    }

    @PostMapping("/add")
    public BankApiResponse addNewCustomer(@RequestBody Bank bank){
        banks.add(bank);
        history.add(new History(bank.getId(), "add", bank.getBalance()));
        return new BankApiResponse("new account added successfully");
    }

    @PutMapping("/update/{index}")
    public BankApiResponse updateCustomer(@PathVariable int index, @RequestBody Bank bank){
        banks.set(index, bank);
        history.add(new History(bank.getId(), "update", bank.getBalance()));
        return new BankApiResponse("account updated successfully");
    }

    @DeleteMapping("/remove/{index}")
    public BankApiResponse deleteCustomer(@PathVariable int index){
        banks.remove(index);
        history.add(new History(banks.get(index).getId(), "remove", banks.get(index).getBalance()));
        return new BankApiResponse("account deleted successfully");
    }

    @PutMapping("/deposit/{index}/{amount}")
    public BankApiResponse depositMoney(@PathVariable int index, @PathVariable double amount){
        banks.get(index).setBalance(banks.get(index).getBalance() + amount);
        history.add(new History(banks.get(index).getId(), "deposit", amount));
        return new BankApiResponse("account deposited successfully new balance: "+ banks.get(index).getBalance());
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public BankApiResponse withdrawMoney(@PathVariable int index,@PathVariable double amount){
        if (banks.get(index).getBalance() >= amount){
            banks.get(index).setBalance(banks.get(index).getBalance() - amount);
            history.add(new History(banks.get(index).getId(), "withdraw", amount));
            return new BankApiResponse("account withdrawn successfully new balance: "+banks.get(index).getBalance());
        }else {
            return new BankApiResponse("insufficient funds");
        }
    }

    @PutMapping("/transfer/{sourceIndex}/{destinationIndex}/{amount}")
    public BankApiResponse transferMoney(@PathVariable int sourceIndex, @PathVariable int destinationIndex, @PathVariable double amount){
        if (banks.get(sourceIndex).getBalance() >= amount){
            banks.get(sourceIndex).setBalance(banks.get(sourceIndex).getBalance() - amount);
            banks.get(destinationIndex).setBalance(banks.get(destinationIndex).getBalance() + amount);
            history.add(new History(banks.get(sourceIndex).getId(), "transfer to: "+banks.get(destinationIndex).getName(), amount));
            return new BankApiResponse("money transferred successfully total of: "+amount+" from: "+banks.get(sourceIndex).getName()+" to: "
                    +banks.get(destinationIndex).getName());
        }else {
            return new BankApiResponse("insufficient funds");
        }
    }


    @PutMapping("/loan/{index}/{amount}")
    public BankApiResponse loanRequest(@PathVariable int index, @PathVariable double amount){
        if (amount <= (banks.get(index).getBalance() * 3.5) && amount <= bankBalance){
            banks.get(index).setBalance(banks.get(index).getBalance() + amount);
            history.add(new History(banks.get(index).getId(), "loan", amount));
            return new BankApiResponse("account loan successfully amount of: "+amount);
        }else if (amount >= bankBalance){
            return new BankApiResponse("amount is too high you need to visit the bank to get a loan of amount: "+amount+" or more");
        }else {
            return new BankApiResponse("you are eligible to get a loan");
        }
    }

    @GetMapping("/get/history")
    public ArrayList<History> getHistory(){
        return history;
    }

    @GetMapping("/get/history/{index}")
    public ArrayList<History> getAccountHistory(@PathVariable int index){
        ArrayList<History> accountHistory = new ArrayList<>();
        for (History h : history){
            if(h.getBankIndex() == index){
                accountHistory.add(h);
            }
        }
        return accountHistory;
    }
}
