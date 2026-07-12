package com.kaif.aggregator.dto;

import com.kaif.aggregator.domain.Ticker;
import com.kaif.aggregator.domain.TradeAction;

public record TradeRequest(Ticker ticker,
                           TradeAction action,
                           Integer quantity) {
}
