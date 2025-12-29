
package es.bcnc.commercial.pricing.application.port.in;

import java.time.LocalDateTime;
import es.bcnc.commercial.pricing.domain.Price;

/**
 * Primary port that defines the use case for retrieving price information.
 * This interface represents the inbound port in the hexagonal architecture.
 */
public interface GetPriceUseCase {
    
    /**
     * Retrieves the price for a given product and brand at a specific date and time.
     *
     * @param brandId   the ID of the brand
     * @param productId the ID of the product
     * @param date      the date and time for which to retrieve the price
     * @return the Price domain object containing the pricing information
     */
    Price getPrice(Long brandId, Long productId, LocalDateTime date);
}
