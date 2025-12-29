package es.bcnc.commercial.pricing.infrastructure.controller;

import es.bcnc.commercial.pricing.application.service.PriceService;
import es.bcnc.commercial.pricing.infrastructure.controller.dto.PriceResponseDto;
import es.bcnc.commercial.pricing.infrastructure.controller.mapper.PriceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * REST controller for price queries.
 */
@RestController
@RequestMapping("/prices")
@RequiredArgsConstructor
public class PriceController {

    private final PriceService service;

    @GetMapping
    public PriceResponseDto getPrice(@RequestParam Long brandId,
                                     @RequestParam Long productId,
                                     @RequestParam
                                     @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                     LocalDateTime date) {
        return PriceMapper.toDto(service.getPrice(brandId, productId, date));
    }
}
