package com.Console_Based.Banking_Application.Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetails {

    private BigInteger accountno;
    private String pass;
}
