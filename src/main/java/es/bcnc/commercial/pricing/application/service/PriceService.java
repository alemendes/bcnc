
package es.bcnc.commercial.pricing.application.service;

import es.bcnc.commercial.pricing.application.port.in.GetPriceUseCase;
import es.bcnc.commercial.pricing.application.port.out.PriceRepositoryPort;
import es.bcnc.commercial.pricing.domain.Price;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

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
