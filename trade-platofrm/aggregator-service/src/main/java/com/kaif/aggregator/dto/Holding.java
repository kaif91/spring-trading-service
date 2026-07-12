package com.kaif.aggregator.dto;


import com.kaif.aggregator.domain.Ticker;

public record Holding(Ticker ticker,
                      Integer quantity) {
}
