package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDate;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceItemRequestDTO {

    private String itemName;

    private String itemType;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;

//    private Long invoiceId;
    private String description;


}
