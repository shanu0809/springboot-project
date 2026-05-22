package com.eazybyteexample.accounts.service;

import com.eazybyteexample.accounts.dto.CustomerDto;

public interface IAccountsService {

    void createAccount(CustomerDto customerDto);
    CustomerDto fetchAccount(String mobileNumber);
    boolean  updateaccount(CustomerDto customerDto);
     boolean deleteAccount(String mobileNo);
}
