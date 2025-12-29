package es.bcnc.commercial.pricing.infrastructure.controller.dto;

import java.time.LocalDateTime;

/**
 * Price response DTO.
 */
public record PriceResponseDto(
        Long productId,
        Long brandId,
        Integer priceList,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Double price
) {}
