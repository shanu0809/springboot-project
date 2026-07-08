package com.eazybyteexample.cards.mapper;

import com.eazybyteexample.cards.Entity.Cards;
import com.eazybyteexample.cards.dto.CardDto;

public class CardMapper {
   public CardDto mapToCardDto(Cards card,CardDto dto){
       dto.setCardNumber(card.getCardNumber());
       dto.setCardType(card.getCardType());
       dto.setMobileNumber(card.getMobileNumber());
       dto.setTotalLimit(card.getTotalLimit());
       dto.setAvailableAmount(card.getAvailableAmount());
       dto.setAmountUsed(card.getAmountUsed());
        return dto;
    }

    public Cards mapToCard(CardDto dto, Cards card){
        card.setCardNumber(dto.getCardNumber());
        card.setCardType(dto.getCardType());
        card.setMobileNumber(dto.getMobileNumber());
        card.setTotalLimit(dto.getTotalLimit());
        card.setAvailableAmount(dto.getAvailableAmount());
        card.setAmountUsed(dto.getAmountUsed());
        return card;
    }
}
