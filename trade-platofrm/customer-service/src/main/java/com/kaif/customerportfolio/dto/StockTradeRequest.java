package com.kaif.customerportfolio.dto;

import com.kaif.customerportfolio.domain.Ticker;
import com.kaif.customerportfolio.domain.TradeAction;

public record StockTradeRequest(Ticker ticker,
                                Integer price,
                                Integer quantity,
                                TradeAction action) {

    public Integer totalPrice(){
        return price * quantity;
    }

}
