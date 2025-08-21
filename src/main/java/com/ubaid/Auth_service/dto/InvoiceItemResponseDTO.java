package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceItemResponseDTO {

    private Long id;

    private Long invoiceId; // or InvoiceResponseDTO

    private String itemName;

    private String itemType;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;

    private String description;
}
