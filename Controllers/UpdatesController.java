package com.Console_Based.Banking_Application.Controllers;


import com.Console_Based.Banking_Application.Models.UserDetails;
import com.Console_Based.Banking_Application.Services.UpdateServices;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;

@RestController
@RequestMapping("/updates")
public class UpdatesController {
     private UpdateServices updateServices;

    public UpdatesController(UpdateServices updateServices) {
        this.updateServices = updateServices;
    }
    @PutMapping("/mobileNo/{mobileNumber}")
    public String mobileNo(@RequestBody UserDetails userDetails, @PathVariable BigInteger mobileNumber) {
        return updateServices.updateMobileNumber(userDetails,mobileNumber);
    }

    @PutMapping("/password/{newPassword}")
    public String changePassword(@RequestBody UserDetails userDetails,  @PathVariable String newPassword) {
        return updateServices.changePassword(userDetails,newPassword);
    }

    @PutMapping("/forgotPass/{addarno}")
    public String forgotPass(@RequestBody UserDetails userDetails, @PathVariable BigInteger addarno) {
        return updateServices.forgotPass(userDetails,addarno);
    }
}
