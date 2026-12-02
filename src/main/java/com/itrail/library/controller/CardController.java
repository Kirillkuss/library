package com.itrail.library.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.itrail.library.aspect.logger.ExecuteEndpointLog;
import com.itrail.library.aspect.metrics.TrackMetrics;
import com.itrail.library.request.card.CardFilterRequest;
import com.itrail.library.response.BaseResponse;
import com.itrail.library.response.CardInfoResponse;
import com.itrail.library.response.CardResponseLazy;
import com.itrail.library.rest.ICardController;
import com.itrail.library.service.CardService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class CardController implements ICardController {
    
    private final CardService cardService;

    @TrackMetrics(layer = "controller")
    @ExecuteEndpointLog
    @Override
    public ResponseEntity<BaseResponse<CardInfoResponse>> getFullInfoCardAndRecord( CardFilterRequest cardFilterRequest) {
        return new ResponseEntity<> ( cardService.getFullInfoCardAndRecord( cardFilterRequest.user(), 
                                                                             cardFilterRequest.page(), 
                                                                             cardFilterRequest.size()), HttpStatus.OK );
    }

    @TrackMetrics(layer = "controller")
    @ExecuteEndpointLog
    @Override
    public ResponseEntity<List<CardResponseLazy>> getLazyCards(int page, int size) {
         return new ResponseEntity<> ( cardService.getLazyCard(page, size), HttpStatus.OK );
    }

    
}
