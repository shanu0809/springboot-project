package com.eazybyteexample.accounts.service.impl;

import com.eazybyteexample.accounts.Mapper.AccountsMapper;
import com.eazybyteexample.accounts.Mapper.CustomerMapper;
import com.eazybyteexample.accounts.constants.AccountsConstants;
import com.eazybyteexample.accounts.dto.AccountsDto;
import com.eazybyteexample.accounts.dto.CustomerDto;
import com.eazybyteexample.accounts.entity.Accounts;
import com.eazybyteexample.accounts.entity.Customer;
import com.eazybyteexample.accounts.exception.CustomerAlreadyExistsException;
import com.eazybyteexample.accounts.exception.ResourceNotFoundException;
import com.eazybyteexample.accounts.repository.AccountsRepository;
import com.eazybyteexample.accounts.repository.CustomerRepository;
import com.eazybyteexample.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import lombok.Locked;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountRepository;
    private CustomerRepository customerRepository;


    public void createAccount(CustomerDto customerDto){
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
       Optional<Customer> optcust = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
       if(optcust.isPresent())
           throw new CustomerAlreadyExistsException("customer already registered with given mobile number "+customerDto.getMobileNumber());
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Anonymous");
       Customer  savedcust = customerRepository.save(customer);
        Accounts acc = accountRepository.save(createNewAccount(savedcust));
        System.out.println("acc "+acc);
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Cutomer", "MobileNumber", mobileNumber)
        );
   Accounts acc =   accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "CustomerId()", customer.getCustomerId().toString())
        );
   CustomerDto customerdto = CustomerMapper.mapToCustomerDto(new CustomerDto(),customer);
        customerdto.setAccdto(AccountsMapper.mapToAccountsDto(acc,new AccountsDto()));
        return customerdto;
    }

    @Override
    public boolean updateaccount(CustomerDto customerDto) {
        boolean isbooll= false;
        AccountsDto dto =  customerDto.getAccdto();
        if(dto!=null) {
            Accounts acc = accountRepository.findById(dto.getAccountNumber()).orElseThrow(
                    () -> new ResourceNotFoundException("Account", "AccountNumber()", dto.getAccountNumber().toString())
            );

            AccountsMapper.mapToAccounts(acc,new AccountsDto());
            acc = accountRepository.save(acc);

            long customerId = acc.getCustomerId();
            Customer customer = customerRepository.findById(customerId).orElseThrow(
                    () -> new ResourceNotFoundException("Customer", "MobileNumber", String.valueOf(customerId))
            );
            CustomerMapper.mapToCustomer(new CustomerDto(), customer);
            customerRepository.save(customer);
            isbooll = true;
        }
        return isbooll;
    }

    private Accounts createNewAccount(Customer customer){
        Accounts acc =new Accounts();
        long accnum = 100000000L + new Random().nextInt(900000000);
        acc.setCustomerId(customer.getCustomerId());
        acc.setAccountNumber(accnum);
        acc.setAccountType(AccountsConstants.SAVINGS);
        acc.setBranchAddress(AccountsConstants.ADDRESS);
        acc.setCreatedAt(LocalDateTime.now());
        acc.setCreatedBy("Anonymous");

        return acc;
    }

    public boolean deleteAccount(String mobileNo){
        Customer cust = customerRepository.findByMobileNumber(mobileNo).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "MobileNumber", mobileNo));
        accountRepository.deleteByCustomerId(cust.getCustomerId());
        customerRepository.deleteById(cust.getCustomerId());

        return true;
    }

}
