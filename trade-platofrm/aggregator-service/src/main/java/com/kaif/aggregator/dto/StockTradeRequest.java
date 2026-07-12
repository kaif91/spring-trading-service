package com.kaif.aggregator.dto;


import com.kaif.aggregator.domain.Ticker;
import com.kaif.aggregator.domain.TradeAction;

public record StockTradeRequest(Ticker ticker,
                                Integer price,
                                Integer quantity,
                                TradeAction action) {

}
