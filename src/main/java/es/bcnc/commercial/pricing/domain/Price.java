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
@Table(name = "PRICES", indexes = {
    @Index(name = "idx_prices_brand_product_date", columnList = "brandId, productId, startDate, endDate")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Price {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "brand_id", nullable = false)
    private Long brandId;
    
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    @Column(name = "price_list", nullable = false)
    private Integer priceList;
    
    @Column(nullable = false)
    private Integer priority;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private Double price;
    
    @Column(nullable = false, length = 3)
    private String currency;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDate;
    
    @Column(name = "end_date", nullable = false)
    private LocalDateTime endDate;
}
