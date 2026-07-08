package com.eazybyteexample.loans.service;

import com.eazybyteexample.loans.dto.LoansDto;

public interface ILoanService {
    void createLoan(String mobileNumber);
    LoansDto fetchLoan(String mobileNumber);
    boolean updateLoan(LoansDto loansdto);
    boolean deleteLoan(String mobileNumber);
}
