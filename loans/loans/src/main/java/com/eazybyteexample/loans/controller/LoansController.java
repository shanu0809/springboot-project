package com.eazybyteexample.loans.controller;

import com.eazybyteexample.loans.constants.LoansConstants;
import com.eazybyteexample.loans.dto.LoansDto;
import com.eazybyteexample.loans.dto.ResponseDto;
import com.eazybyteexample.loans.service.ILoanService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping(path = "/api",produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class LoansController {
    private ILoanService ILoanService;
    @PostMapping("/create")
public ResponseEntity<ResponseDto> createLoan(@RequestParam
                                                  @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                              String mobileNumber){
        ILoanService.createLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(LoansConstants.STATUS_201,LoansConstants.MESSAGE_201));
    }
    @GetMapping("/fetch")
 public ResponseEntity<LoansDto> fetchLoan(@RequestParam @Pattern(regexp = "(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                  String mobileNumber){
     LoansDto loansdto =   ILoanService.fetchLoan(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(loansdto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateLoan(@Valid @RequestBody LoansDto loansdto){
      boolean isUpdated = ILoanService.updateLoan(loansdto);
      if(isUpdated){
          return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(LoansConstants.STATUS_200,LoansConstants.MESSAGE_200));
      }
      else{
          return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseDto(LoansConstants.STATUS_417,LoansConstants.MESSAGE_417_UPDATE));
      }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> updateLoan(@RequestParam @Pattern(regexp="(^$|[0-9]{10})", message="Mobile number must be 10 digits") String mobileNumber){
        boolean isDeleted = ILoanService.deleteLoan(mobileNumber);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(LoansConstants.STATUS_200,LoansConstants.MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseDto(LoansConstants.STATUS_417,LoansConstants.MESSAGE_417_DELETE));
        }
    }
}
