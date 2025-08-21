package com.ubaid.Auth_service.controller;
import com.ubaid.Auth_service.dto.InvoiceItemRequestDTO;
import com.ubaid.Auth_service.dto.InvoiceItemResponseDTO;
import com.ubaid.Auth_service.service.InvoiceItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/invoice-items")
public class InvoiceItemController {

    @Autowired
    private InvoiceItemService invoiceItemService;

    @PostMapping
    public ResponseEntity<InvoiceItemResponseDTO> createInvoiceItem(@RequestBody InvoiceItemRequestDTO requestDTO) {
        InvoiceItemResponseDTO responseDTO = invoiceItemService.createInvoiceItem(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceItemResponseDTO> getInvoiceItem(@PathVariable Long id) {
        InvoiceItemResponseDTO responseDTO = invoiceItemService.getInvoiceItem(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvoiceItemResponseDTO> updateInvoiceItem(@PathVariable Long id, @RequestBody InvoiceItemRequestDTO requestDTO) {
        InvoiceItemResponseDTO responseDTO = invoiceItemService.updateInvoiceItem(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInvoiceItem(@PathVariable Long id) {
        invoiceItemService.deleteInvoiceItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<InvoiceItemResponseDTO>> getAllInvoiceItems() {
        List<InvoiceItemResponseDTO> invoiceItems = invoiceItemService.getAllInvoiceItems();
        return ResponseEntity.ok(invoiceItems);
    }
}
