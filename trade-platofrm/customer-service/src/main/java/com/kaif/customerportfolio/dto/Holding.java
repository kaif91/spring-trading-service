package com.kaif.customerportfolio.dto;

import com.kaif.customerportfolio.domain.Ticker;

public record Holding(Ticker ticker,
                      Integer quantity) {
}
