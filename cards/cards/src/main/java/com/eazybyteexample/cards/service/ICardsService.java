package com.eazybyteexample.cards.service;

import com.eazybyteexample.cards.Entity.Cards;
import com.eazybyteexample.cards.Repository.CardsRepository;
import com.eazybyteexample.cards.constant.CardsConstant;
import com.eazybyteexample.cards.dto.CardDto;
import com.eazybyteexample.cards.exception.CardAlreadyExistException;
import com.eazybyteexample.cards.exception.ResourceNotFoundException;
import com.eazybyteexample.cards.mapper.CardMapper;
import com.eazybyteexample.cards.service.impl.ICardServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.smartcardio.Card;
import java.util.Optional;
import java.util.Random;

@Service
public class ICardsService implements ICardServiceInterface {
    @Autowired
    CardsRepository CardsRepository;
    CardMapper CardMapper;

    public void createCards(String mobileNumber) {
    Optional<Cards> optCard = CardsRepository.findByMobileNumber(mobileNumber);
        if(optCard.isPresent()){
            throw new CardAlreadyExistException("Card already registered with given mobileNumber "+mobileNumber);
        }
        CardsRepository.save(createNewCard(mobileNumber));
    }

    private Cards createNewCard(String mobileNumber) {
        Cards newCard = new Cards();
        long randomCardNumber = 100000000000L + new Random().nextInt(90000000);
        newCard.setCardNumber(Long.toString(randomCardNumber));
        newCard.setMobileNumber(mobileNumber);
        newCard.setCardType(CardsConstant.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstant.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstant.NEW_CARD_LIMIT);
        return newCard;
    }

    @Override
    public CardDto fetchCard(String mobileNumber) {
        Cards cardsData = CardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Cards ","MobileNumber ",mobileNumber));
        return CardMapper.mapToCardDto(cardsData, new CardDto());
    }

    @Override
    public boolean updateCard(CardDto carddto) {
        Cards card = CardsRepository.findByCardNumber(carddto.getCardNumber()).orElseThrow(
                () ->new ResourceNotFoundException("Cards","MobileNUmber",carddto.getCardNumber())
        );

         CardMapper.mapToCard(carddto,card);
     CardsRepository.save(card);
     return true;
    }

    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards cardsData = CardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Cards ","MobileNumber ",mobileNumber));
        CardsRepository.deleteById(cardsData.getCardId());
        return true;
    }
}
