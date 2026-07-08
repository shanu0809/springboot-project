package com.eazybyteexample.cards.controller;

import com.eazybyteexample.cards.constant.CardsConstant;
import com.eazybyteexample.cards.dto.CardDto;
import com.eazybyteexample.cards.dto.ErrorResponseDto;
import com.eazybyteexample.cards.dto.ResponseDto;
import com.eazybyteexample.cards.service.ICardsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "",
        description=""
)
@RestController
@RequestMapping(path = "/api", produces={MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class CardController {
    @Autowired
    private ICardsService iCardsService;
    @Operation(
            summary = "create card rest api",
            description = "to create new card"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "card created successfully"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "internal server error",
                    content = @Content(
                            schema = @Schema(
                            implementation = ErrorResponseDto.class
                            ))
            )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@Valid
                                                      @Pattern(regexp = "(^$|[0-9]{10})", message="mobile number should be of 10 digits")
                                                      @RequestParam  String mobileNumber){
    iCardsService.createCards(mobileNumber);
    return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(
        CardsConstant.STATUS_201,CardsConstant.MESSAGE_201));

    }

    @Operation(
            summary = "fetch card details rest api",
            description = "to fetch card details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "card details fetched successfully"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "internal server error"
            )
    }

    )

    @GetMapping("/fetch")
    public ResponseEntity<CardDto> FetchCard(@Valid
                                                  @Pattern(regexp = "(^$|[0-9]{10})", message="mobile number should be of 10 digits")
                                                @RequestParam  String mobileNumber){
        CardDto dto = iCardsService.fetchCard(mobileNumber);
        return ResponseEntity.status(HttpStatus.FOUND).body(dto);

    }
    @Operation(
            summary = "update card details rest api",
            description = "to update card details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "card details fetched successfully"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "internal server error",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponseDto.class
                            ))
            )
    }

    )
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> UpdateCard(@Valid @RequestBody CardDto carddto){
        boolean isUpdated = iCardsService.updateCard(carddto);
        if(isUpdated){
            return ResponseEntity.status(HttpStatus.OK).body(
                    new ResponseDto(CardsConstant.STATUS_201, CardsConstant.MESSAGE_201));
        }
        else{
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ResponseDto(CardsConstant.STATUS_417, CardsConstant.MESSAGE_417_UPDATE));
        }
    }
    @Operation(
            summary = "delete card details rest api",
            description = "to delete card details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "card details fetched successfully"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "internal server error",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponseDto.class
                            ))
            )
    }

    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCard(@Valid
                                             @Pattern(regexp = "(^$|[0-9]{10})", message="mobile number should be of 10 digits")
                                            @RequestParam String mobileNumber){
        boolean isDeleted = iCardsService.deleteCard(mobileNumber);
        if(isDeleted) {
            return ResponseEntity.status(HttpStatus.OK).body(
            new ResponseDto(
                    CardsConstant.STATUS_200, CardsConstant.MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.OK).body(
                    new ResponseDto(
                            CardsConstant.STATUS_417, CardsConstant.MESSAGE_417_DELETE));
        }

    }

}
