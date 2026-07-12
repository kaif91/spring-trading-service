package com.kaif.customerportfolio.dto;

import com.kaif.customerportfolio.domain.Ticker;
import com.kaif.customerportfolio.domain.TradeAction;

public record StockTradeResponse(Integer customerId,
                                 Ticker ticker,
                                 Integer price,
                                 Integer quantity,
                                 TradeAction action,
                                 Integer totalPrice,
                                 Integer balance) {
}
