
package es.bcnc.commercial.pricing.application.port.out;

import java.time.LocalDateTime;
import java.util.Optional;
import es.bcnc.commercial.pricing.domain.Price;

public interface PriceRepositoryPort {
    Optional<Price> findApplicablePrice(Long brandId, Long productId, LocalDateTime date);
}
