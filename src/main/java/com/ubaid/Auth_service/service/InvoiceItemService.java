package com.ubaid.Auth_service.service;

import com.ubaid.Auth_service.dto.InvoiceItemRequestDTO;
import com.ubaid.Auth_service.dto.InvoiceItemResponseDTO;
import com.ubaid.Auth_service.entity.Invoice;
import com.ubaid.Auth_service.entity.InvoiceItem;
import com.ubaid.Auth_service.repository.InvoiceItemRepository;
import com.ubaid.Auth_service.repository.InvoiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class InvoiceItemService {

    @Autowired
    private InvoiceItemRepository invoiceItemRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    public InvoiceItemResponseDTO createInvoiceItem(InvoiceItemRequestDTO requestDTO) {
        Invoice invoice = invoiceRepository.findById(requestDTO.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        InvoiceItem invoiceItem = new InvoiceItem();
        mapToInvoiceItemEntity(invoiceItem, requestDTO, invoice);
        invoiceItem = invoiceItemRepository.save(invoiceItem);
        return mapToInvoiceItemResponseDTO(invoiceItem);
    }

    public InvoiceItemResponseDTO getInvoiceItem(Long id) {
        InvoiceItem invoiceItem = invoiceItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("InvoiceItem not found"));
        return mapToInvoiceItemResponseDTO(invoiceItem);
    }

    public InvoiceItemResponseDTO updateInvoiceItem(Long id, InvoiceItemRequestDTO requestDTO) {
        InvoiceItem invoiceItem = invoiceItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("InvoiceItem not found"));
        Invoice invoice = invoiceRepository.findById(requestDTO.getInvoiceId())
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        mapToInvoiceItemEntity(invoiceItem, requestDTO, invoice);
        invoiceItem = invoiceItemRepository.save(invoiceItem);
        return mapToInvoiceItemResponseDTO(invoiceItem);
    }

    public void deleteInvoiceItem(Long id) {
        if (!invoiceItemRepository.existsById(id)) {
            throw new RuntimeException("InvoiceItem not found");
        }
        invoiceItemRepository.deleteById(id);
    }

    public List<InvoiceItemResponseDTO> getAllInvoiceItems() {
        return invoiceItemRepository.findAll().stream()
                .map(this::mapToInvoiceItemResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToInvoiceItemEntity(InvoiceItem invoiceItem, InvoiceItemRequestDTO requestDTO, Invoice invoice) {
        invoiceItem.setInvoice(invoice);
        invoiceItem.setItemName(requestDTO.getItemName());
        invoiceItem.setItemType(requestDTO.getItemType());
        invoiceItem.setQuantity(requestDTO.getQuantity());
        invoiceItem.setUnitPrice(requestDTO.getUnitPrice());
        invoiceItem.setTotalPrice(requestDTO.getTotalPrice());
        invoiceItem.setDescription(requestDTO.getDescription());
    }

    private InvoiceItemResponseDTO mapToInvoiceItemResponseDTO(InvoiceItem invoiceItem) {
        InvoiceItemResponseDTO responseDTO = new InvoiceItemResponseDTO();
        responseDTO.setId(invoiceItem.getId());
        responseDTO.setInvoiceId(invoiceItem.getInvoice().getId());
        responseDTO.setItemName(invoiceItem.getItemName());
        responseDTO.setItemType(invoiceItem.getItemType());
        responseDTO.setQuantity(invoiceItem.getQuantity());
        responseDTO.setUnitPrice(invoiceItem.getUnitPrice());
        responseDTO.setTotalPrice(invoiceItem.getTotalPrice());
        responseDTO.setDescription(invoiceItem.getDescription());
        return responseDTO;
    }
}
