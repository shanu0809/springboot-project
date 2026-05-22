package com.eazybyteexample.accounts.Mapper;

import com.eazybyteexample.accounts.dto.CustomerDto;
import com.eazybyteexample.accounts.entity.Customer;

public class CustomerMapper {
    public static CustomerDto mapToCustomerDto(CustomerDto customerdto, Customer customer){
        customerdto.setName(customer.getName());
        customerdto.setEmail(customer.getEmail());
        customerdto.setMobileNumber(customer.getMobileNumber());

        return  customerdto;
    }

    public static Customer mapToCustomer(CustomerDto customerdto, Customer customer){
        customer.setName(customerdto.getName());
        customer.setEmail(customerdto.getEmail());
        customer.setMobileNumber(customerdto.getMobileNumber());

        return  customer;
    }
}
