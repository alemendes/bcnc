package es.bcnc.commercial.pricing.infrastructure.controller;

import es.bcnc.commercial.pricing.application.service.PriceService;
import es.bcnc.commercial.pricing.infrastructure.controller.dto.PriceResponseDto;
import es.bcnc.commercial.pricing.infrastructure.controller.mapper.PriceMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * REST controller that handles HTTP requests related to price queries.
 * This controller exposes an endpoint to retrieve pricing information
 * based on brand ID, product ID, and application date.
 * 
 * The controller follows RESTful principles and returns responses in JSON format.
 */
@Validated
@RestController
@RequestMapping(value = "/prices", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
@Tag(name = "Price API", description = "API for retrieving price information")
public class PriceController {

    private final PriceService service;

    @Operation(
        summary = "Get price for a product and brand at a specific date",
        description = "Returns the applicable price for a given product, brand and application date"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved the price",
            content = @Content(schema = @Schema(implementation = PriceResponseDto.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid input parameters"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No price found for the given criteria"
        )
    })
    @GetMapping
    public ResponseEntity<PriceResponseDto> getPrice(
            @Parameter(description = "Brand identifier", required = true, example = "1")
            @RequestParam @NotNull @Positive Long brandId,
            
            @Parameter(description = "Product identifier", required = true, example = "35455")
            @RequestParam @NotNull @Positive Long productId,
            
            @Parameter(description = "Date and time for price application (ISO format)", 
                      required = true, 
                      example = "2020-06-14T10:00:00")
            @RequestParam 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            @NotNull LocalDateTime date) {
        
        return ResponseEntity.ok(
            PriceMapper.toDto(service.getPrice(brandId, productId, date))
        );
    }
}
