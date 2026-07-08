package com.eazybyteexample.cards.service.impl;

import com.eazybyteexample.cards.dto.CardDto;

public interface ICardServiceInterface {
    void createCards(String mobileNumber);

    CardDto fetchCard(String mobileNumber);

    boolean updateCard(CardDto carddto);

    boolean deleteCard(String mobileNumber);

}