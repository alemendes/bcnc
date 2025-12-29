package es.bcnc.commercial.pricing.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Represents a price entity in the domain model.
 * This aggregate root contains all the pricing information for a product
 * from a specific brand during a specific time period.
 *
 * The price is determined by the combination of brand, product, date range,
 * and priority when multiple prices are applicable.
 */
@Entity
@Table(name = "PRICES")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Price {

    @Id
    @GeneratedValue
    private Long id;

    private Long brandId;
    private Long productId;
    private Integer priceList;
    private Integer priority;
    private Double price;
    private String currency;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
