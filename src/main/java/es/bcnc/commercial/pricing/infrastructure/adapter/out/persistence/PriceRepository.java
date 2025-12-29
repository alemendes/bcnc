
package es.bcnc.commercial.pricing.infrastructure.adapter.out.persistence;

import es.bcnc.commercial.pricing.application.port.out.PriceRepositoryPort;
import es.bcnc.commercial.pricing.domain.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PriceRepository extends JpaRepository<Price, Long>, PriceRepositoryPort {

    @Override
    default Optional<Price> findApplicablePrice(Long brandId, Long productId, LocalDateTime date) {
        return findFirstByBrandIdAndProductIdAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByPriorityDesc(
                brandId, productId, date, date);
    }

    Optional<Price> findFirstByBrandIdAndProductIdAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByPriorityDesc(
            Long brandId, Long productId, LocalDateTime start, LocalDateTime end);
}
