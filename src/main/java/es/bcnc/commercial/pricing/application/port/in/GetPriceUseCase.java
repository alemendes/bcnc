
package es.bcnc.commercial.pricing.application.port.in;

import java.time.LocalDateTime;
import es.bcnc.commercial.pricing.domain.Price;

public interface GetPriceUseCase {
    Price getPrice(Long brandId, Long productId, LocalDateTime date);
}
