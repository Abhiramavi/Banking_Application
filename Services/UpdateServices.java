package com.Console_Based.Banking_Application.Services;


import com.Console_Based.Banking_Application.Models.AccountCreationModel;
import com.Console_Based.Banking_Application.Models.UserDetails;
import com.Console_Based.Banking_Application.Repositories.AccountCreationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
@Service
public class UpdateServices {

    @Autowired
    private AccountCreationRepo accountCreationRepo;

    public String updateMobileNumber(UserDetails userDetails, BigInteger mobileNumber) {

        if(userDetails!=null){
            AccountCreationModel userD = accountCreationRepo.findById(userDetails.getAccountno()).orElse(null);
            if(userD!=null){
                if(userD.getPassword().equals(userDetails.getPass())){
                    userD.setNumber(mobileNumber);
                    accountCreationRepo.save(userD);
                    return "Mobile Number Updated Successfully, new mobile number is "+ mobileNumber;
                }
                return "Account does not Exist";
            }
            return "Credentials are missing";
        }
        return "Error in method ";

    }

    public String changePassword(UserDetails userDetails, String newPassword) {
        if(userDetails!=null){
            AccountCreationModel userD = accountCreationRepo.findById(userDetails.getAccountno()).orElse(null);
            if(userD!=null){
                if(userD.getPassword().equals(userDetails.getPass())){
                    userD.setPassword(newPassword);
                    accountCreationRepo.save(userD);
                    return "Password Updated Successfully, new password is "+ newPassword;
                }
                else{
                    return "Your Old Password Does Not Match";
                }
            }
            return "Credentials are missing";
        }
        return "Account does not Exist";
    }

    public String forgotPass(UserDetails userDetails, BigInteger addarno) {
        if(userDetails!=null){
            AccountCreationModel userD = accountCreationRepo.findById(userDetails.getAccountno()).orElse(null);
            if(userD!=null){
                if(userD.getAddarNo().equals(addarno)){
                    userD.setPassword(userDetails.getPass());
                    accountCreationRepo.save(userD);
                    return "Your new password is "+ userDetails.getPass();
                }
                else{
                    return " addar number doesn't match";
                }
            }
            return "Credentials are missing";
        }
        return "Account does not Exist";
    }
}


