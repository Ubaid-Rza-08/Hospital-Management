package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.InvoiceItemResponseDTO;
import com.ubaid.Auth_service.dto.InvoiceRequestDTO;
import com.ubaid.Auth_service.dto.InvoiceResponseDTO;
import com.ubaid.Auth_service.entity.Appointment;
import com.ubaid.Auth_service.entity.Invoice;
import com.ubaid.Auth_service.entity.InvoiceItem;
import com.ubaid.Auth_service.entity.Patient;
import com.ubaid.Auth_service.repository.AppointmentRepository;
import com.ubaid.Auth_service.repository.InvoiceItemRepository;
import com.ubaid.Auth_service.repository.InvoiceRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private InvoiceItemRepository invoiceItemRepository;

    public InvoiceResponseDTO createInvoice(InvoiceRequestDTO requestDTO) {
        Invoice invoice = new Invoice();
        mapToInvoiceEntity(invoice, requestDTO);
        invoice = invoiceRepository.save(invoice);
        if (requestDTO.getInvoiceItems() != null) {
            Set<InvoiceItem> invoiceItems = requestDTO.getInvoiceItems().stream()
                    .map(itemDTO -> {
                        InvoiceItem item = new InvoiceItem();
                        item.setInvoice(invoice);
                        item.setItemName(itemDTO.getItemName());
                        item.setItemType(itemDTO.getItemType());
                        item.setQuantity(itemDTO.getQuantity());
                        item.setUnitPrice(itemDTO.getUnitPrice());
                        item.setTotalPrice(itemDTO.getTotalPrice());
                        item.setDescription(itemDTO.getDescription());
                        return item;
                    })
                    .collect(Collectors.toSet());
            invoice.setInvoiceItems(invoiceItems);
            invoiceItemRepository.saveAll(invoiceItems);
        }
        return mapToInvoiceResponseDTO(invoice);
    }

    public InvoiceResponseDTO getInvoice(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        return mapToInvoiceResponseDTO(invoice);
    }

    public InvoiceResponseDTO updateInvoice(Long id, InvoiceRequestDTO requestDTO) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        mapToInvoiceEntity(invoice, requestDTO);
        invoice.getInvoiceItems().clear();
        if (requestDTO.getInvoiceItems() != null) {
            Set<InvoiceItem> invoiceItems = requestDTO.getInvoiceItems().stream()
                    .map(itemDTO -> {
                        InvoiceItem item = new InvoiceItem();
                        item.setInvoice(invoice);
                        item.setItemName(itemDTO.getItemName());
                        item.setItemType(itemDTO.getItemType());
                        item.setQuantity(itemDTO.getQuantity());
                        item.setUnitPrice(itemDTO.getUnitPrice());
                        item.setTotalPrice(itemDTO.getTotalPrice());
                        item.setDescription(itemDTO.getDescription());
                        return item;
                    })
                    .collect(Collectors.toSet());
            invoice.setInvoiceItems(invoiceItems);
        }
        invoice = invoiceRepository.save(invoice);
        return mapToInvoiceResponseDTO(invoice);
    }

    public void deleteInvoice(Long id) {
        if (!invoiceRepository.existsById(id)) {
            throw new RuntimeException("Invoice not found");
        }
        invoiceRepository.deleteById(id);
    }

    public List<InvoiceResponseDTO> getAllInvoices() {
        return invoiceRepository.findAll().stream()
                .map(this::mapToInvoiceResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToInvoiceEntity(Invoice invoice, InvoiceRequestDTO requestDTO) {
        invoice.setInvoiceNumber(requestDTO.getInvoiceNumber());
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        invoice.setPatient(patient);
        Appointment appointment = appointmentRepository.findById(requestDTO.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        invoice.setAppointment(appointment);
        invoice.setTotalAmount(requestDTO.getTotalAmount());
        invoice.setTaxAmount(requestDTO.getTaxAmount());
        invoice.setDiscountAmount(requestDTO.getDiscountAmount());
        invoice.setNetAmount(requestDTO.getNetAmount());
        invoice.setStatus(requestDTO.getStatus());
        invoice.setInvoiceDate(requestDTO.getInvoiceDate());
        invoice.setDueDate(requestDTO.getDueDate());
    }

    private InvoiceResponseDTO mapToInvoiceResponseDTO(Invoice invoice) {
        InvoiceResponseDTO responseDTO = new InvoiceResponseDTO();
        responseDTO.setId(invoice.getId());
        responseDTO.setInvoiceNumber(invoice.getInvoiceNumber());
        responseDTO.setPatientId(invoice.getPatient().getId());
        responseDTO.setAppointmentId(invoice.getAppointment().getId());
        responseDTO.setTotalAmount(invoice.getTotalAmount());
        responseDTO.setTaxAmount(invoice.getTaxAmount());
        responseDTO.setDiscountAmount(invoice.getDiscountAmount());
        responseDTO.setNetAmount(invoice.getNetAmount());
        responseDTO.setStatus(invoice.getStatus());
        responseDTO.setInvoiceDate(invoice.getInvoiceDate());
        responseDTO.setDueDate(invoice.getDueDate());
        responseDTO.setCreatedAt(invoice.getCreatedAt());
        responseDTO.setInvoiceItems(invoice.getInvoiceItems().stream()
                .map(item -> {
                    InvoiceItemResponseDTO itemDTO = new InvoiceItemResponseDTO();
                    itemDTO.setId(item.getId());
                    itemDTO.setInvoiceId(item.getInvoice().getId());
                    itemDTO.setItemName(item.getItemName());
                    itemDTO.setItemType(item.getItemType());
                    itemDTO.setQuantity(item.getQuantity());
                    itemDTO.setUnitPrice(item.getUnitPrice());
                    itemDTO.setTotalPrice(item.getTotalPrice());
                    itemDTO.setDescription(item.getDescription());
                    return itemDTO;
                })
                .collect(Collectors.toSet()));
        return responseDTO;
    }
}

