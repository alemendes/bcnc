
package es.bcnc.commercial.pricing.application.port.out;

import java.time.LocalDateTime;
import java.util.Optional;
import es.bcnc.commercial.pricing.domain.Price;

/**
 * Secondary port that defines the contract for price data access operations.
 * This interface represents the outbound port in the hexagonal architecture
 * and is implemented by the infrastructure layer.
 */
public interface PriceRepositoryPort {
    
    /**
     * Finds the applicable price for a given brand, product and date.
     *
     * @param brandId   the ID of the brand
     * @param productId the ID of the product
     * @param date      the date and time for which to find the applicable price
     * @return an Optional containing the applicable Price if found, empty otherwise
     */
    Optional<Price> findApplicablePrice(Long brandId, Long productId, LocalDateTime date);
}
