
package es.bcnc.commercial.pricing.application.service;

import es.bcnc.commercial.pricing.application.port.in.GetPriceUseCase;
import es.bcnc.commercial.pricing.application.port.out.PriceRepositoryPort;
import es.bcnc.commercial.pricing.domain.Price;
import es.bcnc.commercial.pricing.exception.PriceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Service implementation for price-related operations.
 * This class implements the GetPriceUseCase interface and serves as the application
 * service in the domain-driven design architecture.
 * 
 * It orchestrates the flow of data between the inbound port (use case) and
 * the outbound port (repository).
 */
@Service
@RequiredArgsConstructor
public class PriceService implements GetPriceUseCase {

    private final PriceRepositoryPort repository;

    @Override
    public Price getPrice(Long brandId, Long productId, LocalDateTime date) {
        return repository.findApplicablePrice(brandId, productId, date)
                .orElseThrow(() -> new PriceNotFoundException("Price not found"));
    }
}
