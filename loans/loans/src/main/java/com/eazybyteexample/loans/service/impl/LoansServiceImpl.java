package com.eazybyteexample.loans.service.impl;

import com.eazybyteexample.loans.constants.LoansConstants;
import com.eazybyteexample.loans.dto.LoansDto;
import com.eazybyteexample.loans.entity.Loans;
import com.eazybyteexample.loans.exception.LoansAlreadyExistsException;
import com.eazybyteexample.loans.exception.ResourceNotFoundException;
import com.eazybyteexample.loans.mapper.LoansMapper;
import com.eazybyteexample.loans.repository.LoansRepository;
import com.eazybyteexample.loans.service.ILoanService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
@Data
public class LoansServiceImpl implements ILoanService {

    private LoansRepository loansRepository;
    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> optloan = loansRepository.findByMobileNumber(mobileNumber);
        if(optloan.isPresent()){
            throw new LoansAlreadyExistsException("Loan already registered with given mobileNumber "+mobileNumber);
        }
        loansRepository.save(createNewLoan(mobileNumber));
    }
    private Loans createNewLoan(String mobileNumber){
        Loans newLoan = new Loans();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomLoanNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }

    @Override
    public LoansDto fetchLoan(String mobileNumber) {
       Loans loans =  loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
               () -> new ResourceNotFoundException("Loan","mobileNumber",mobileNumber)
       );
        return LoansMapper.mapToLoansDto(loans,new LoansDto());
    }

    @Override
    public boolean updateLoan(LoansDto loansdto) {
        Loans loans = loansRepository.findByLoanNumber(loansdto.getLoanNumber()).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "LoanNumber", loansdto.getLoanNumber()));
        LoansMapper.mapToLoans(loansdto,loans);
        loansRepository.save(loans);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loan", "mobileNumber", mobileNumber)
        );
        loansRepository.deleteById(loans.getLoanId());
        return true;
    }
}
