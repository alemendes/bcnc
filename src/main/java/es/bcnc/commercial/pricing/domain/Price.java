package es.bcnc.commercial.pricing.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Price aggregate root.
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
