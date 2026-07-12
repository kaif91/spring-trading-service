package com.kaif.aggregator.dto;

import com.kaif.aggregator.domain.Ticker;

public record StockPriceResponse(Ticker ticker,
                                 Integer price) {
}
