package com.eazybyteexample.accounts.controller;






import com.eazybyteexample.accounts.constants.AccountsConstants;
import com.eazybyteexample.accounts.dto.CustomerDto;
import com.eazybyteexample.accounts.dto.ResponseDto;
import com.eazybyteexample.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Tag(
        name="CRUD REST API for accounts in eazybank",
        description ="crud rest api ineazybank to create, update, fetch and delete  account details"
)
@RestController
@RequestMapping(path="/api", produces= {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class AccountController {

    @Autowired //either it could be used or if only construction is created then @allargsconstructor will use contructor  autowiring instead of field autowiring
    private IAccountsService iAccountsService;

@Operation(
        summary = "create account rest api",
        description = "to create new customer and acount inside eazybank"
)
@ApiResponses({
        @ApiResponse(
                responseCode = "201",
                description = "Http status created"
        ),
        @ApiResponse(
                responseCode = "500",
                description = "Http status Internal server error",
                content = @Content(
                        schema = @Schema(implementation = ErrorResponseDto.class)
    )
        )
})

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto){
        iAccountsService.createAccount(customerDto); //ifno error encounter next statement will be executed else global error will be thrown
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> FetchAccountDetails(@RequestParam String mobileNumber){
      CustomerDto cust =  iAccountsService.fetchAccount(mobileNumber); //ifno error encounter next statement will be executed else global error will be thrown
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(cust);
    }
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccount(@RequestBody CustomerDto customerDto){
        boolean isUpdated = iAccountsService.updateaccount(customerDto);
      if(isUpdated) {
          return ResponseEntity
                  .status(HttpStatus.OK)
                  .body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
      }
      else {
          return ResponseEntity
                  .status(HttpStatus.INTERNAL_SERVER_ERROR)
                  .body(new ResponseDto(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
      }
    }
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam String mobileNumber){
        boolean isUpdated = iAccountsService.deleteAccount(mobileNumber);
        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
        }
        else {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(AccountsConstants.STATUS_500,AccountsConstants.MESSAGE_500));
        }
    }
}
