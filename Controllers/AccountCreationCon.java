package com.Console_Based.Banking_Application.Controllers;

import com.Console_Based.Banking_Application.Models.AccountCreationModel;
import com.Console_Based.Banking_Application.Services.AccountCreationSer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@RestController
public class AccountCreationCon {

    @Autowired
    private AccountCreationSer accountCreationSer;

    public AccountCreationCon(AccountCreationSer accountCreationSer) {
        this.accountCreationSer = accountCreationSer;
    }

    @PostMapping("/creation")
    public String createAccount(@RequestBody AccountCreationModel accountCreationModel) {
        System.out.println(accountCreationModel.getOccupation());
        return accountCreationSer.createAccount(accountCreationModel);
    }

    @GetMapping("/login/{accountno}/{pass}")
    public AccountCreationModel login(@PathVariable BigInteger accountno, @PathVariable String pass) {
        return accountCreationSer.login(accountno, pass);
    }

    @PutMapping("/Deposit/{accountno}/{pass}/{amount}")
    public String deposit(@PathVariable BigInteger accountno, @PathVariable String pass, @PathVariable int amount) {
        return accountCreationSer.deposit(accountno,pass,amount);
    }

    @PutMapping("/With/{accountno}/{pass}/{amount}")
    public String withdrawal(@PathVariable BigInteger accountno, @PathVariable String pass, @PathVariable int amount) {
        return accountCreationSer.withdrawal(accountno,pass,amount);
    }

}