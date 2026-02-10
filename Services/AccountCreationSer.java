package com.Console_Based.Banking_Application.Services;

import com.Console_Based.Banking_Application.Models.AccountCreationModel;
import com.Console_Based.Banking_Application.Repositories.AccountCreationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigInteger;
import java.util.List;

@Service
public class AccountCreationSer {

    @Autowired
    private AccountCreationRepo accountCreationRepo;

    public String createAccount(AccountCreationModel accountCreationModel) {
        int birthYear = accountCreationModel.getDateOfBirth().getYear(); // e.g. 2002

        String pan = accountCreationModel.getPanCardNo();
        String panLast4 = pan.substring(pan.length() - 4); // e.g. 1234

        String aadhaar = accountCreationModel.getAddarNo().toString();
        String aadhaarLast4 = aadhaar.substring(aadhaar.length() - 4); // e.g. 5678

        String accountNumberStr = panLast4 + birthYear + aadhaarLast4;
        char[] cc = accountNumberStr.toCharArray();
        char temp;
        for(int i = 0; i < cc.length-1; i++){
            temp = cc[i+1];
            cc[i+1] = cc[i];
            cc[i] = temp;
        }
        String accountNumber1 = new String(cc);

        // 5. Convert to BigInteger and set account number
        BigInteger accountNumber = new BigInteger(accountNumber1);
        accountCreationModel.setAccountNumber(accountNumber);
        accountCreationRepo.save(accountCreationModel);

        return "Your Account number : "+accountNumber+" and Password is : "+accountCreationModel.getPassword() ;

    }


    public AccountCreationModel login(BigInteger accountno, String pass) {
        AccountCreationModel userDetails = accountCreationRepo.findById(accountno).orElse(null);
        if (userDetails == null) {
            return null;
        }
        if (userDetails.getPassword().equals(pass)) {
            return userDetails;
        }
        return null;
    }

    public String deposit(BigInteger accountno, String pass, int amount) {
        AccountCreationModel userD = accountCreationRepo.findById(accountno).orElse(null);
        if (userD == null) {
            return "Account does not exist";
        }
        if (userD.getPassword().equals(pass)) {
            userD.setBalance(userD.getBalance() + amount);
            accountCreationRepo.save(userD);
            return "Account has been deposited, Total Balance : "+userD.getBalance();
        }
        return "Account does not exist";
    }

    public String withdrawal(@PathVariable BigInteger accountno, @PathVariable String pass, @PathVariable int amount) {
        AccountCreationModel userDetails =  accountCreationRepo.findById(accountno).orElse(null);
        if (userDetails == null) {
            return "Account does not exist";
        }
        if (userDetails.getPassword().equals(pass)) {
            double am = userDetails.getBalance();
            if(amount>am){
                return "Insufficient Balance";
            }
            userDetails.setBalance(userDetails.getBalance() - amount);
            accountCreationRepo.save(userDetails);
            if(userDetails.getBalance()==0){
                return "Your Account has 0 balance Please try to make a Deposit";
            }
            return "Account has been withdrawal, Total Balance : "+userDetails.getBalance();
        }
        else{
            return "Incorrect Password";
        }
    }


}