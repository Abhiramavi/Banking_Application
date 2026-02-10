package com.Console_Based.Banking_Application.Repositories;

import com.Console_Based.Banking_Application.Models.AccountCreationModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface AccountCreationRepo extends JpaRepository<AccountCreationModel, BigInteger> {
}
