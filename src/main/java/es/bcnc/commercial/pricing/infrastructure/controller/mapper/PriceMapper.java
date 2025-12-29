package es.bcnc.commercial.pricing.infrastructure.controller.mapper;

import es.bcnc.commercial.pricing.domain.Price;
import es.bcnc.commercial.pricing.infrastructure.controller.dto.PriceResponseDto;

/**
 * Mapper for Price to DTO.
 */
public final class PriceMapper {

    private PriceMapper() {}

    public static PriceResponseDto toDto(Price price) {
        return new PriceResponseDto(
                price.getProductId(),
                price.getBrandId(),
                price.getPriceList(),
                price.getStartDate(),
                price.getEndDate(),
                price.getPrice()
        );
    }
}
