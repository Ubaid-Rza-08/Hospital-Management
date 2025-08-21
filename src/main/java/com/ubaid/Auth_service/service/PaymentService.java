package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.PaymentRequestDTO;
import com.ubaid.Auth_service.dto.PaymentResponseDTO;
import com.ubaid.Auth_service.entity.Appointment;
import com.ubaid.Auth_service.entity.Patient;
import com.ubaid.Auth_service.entity.Payment;
import com.ubaid.Auth_service.repository.AppointmentRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import com.ubaid.Auth_service.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    public PaymentResponseDTO createPayment(PaymentRequestDTO requestDTO) {
        Payment payment = new Payment();
        mapToPaymentEntity(payment, requestDTO);
        payment = paymentRepository.save(payment);
        return mapToPaymentResponseDTO(payment);
    }

    public PaymentResponseDTO getPayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return mapToPaymentResponseDTO(payment);
    }

    public PaymentResponseDTO updatePayment(Long id, PaymentRequestDTO requestDTO) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        mapToPaymentEntity(payment, requestDTO);
        payment = paymentRepository.save(payment);
        return mapToPaymentResponseDTO(payment);
    }

    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found");
        }
        paymentRepository.deleteById(id);
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(this::mapToPaymentResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToPaymentEntity(Payment payment, PaymentRequestDTO requestDTO) {
        payment.setPaymentId(requestDTO.getPaymentId());
        Appointment appointment = appointmentRepository.findById(requestDTO.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        payment.setAppointment(appointment);
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        payment.setPatient(patient);
        payment.setAmount(requestDTO.getAmount());
        payment.setStatus(requestDTO.getStatus());
        payment.setMethod(requestDTO.getMethod());
        payment.setTransactionId(requestDTO.getTransactionId());
        payment.setPaymentDate(requestDTO.getPaymentDate());
        payment.setDescription(requestDTO.getDescription());
        payment.setInsuranceCoveredAmount(requestDTO.getInsuranceCoveredAmount());
        payment.setPatientPaidAmount(requestDTO.getPatientPaidAmount());
    }

    private PaymentResponseDTO mapToPaymentResponseDTO(Payment payment) {
        PaymentResponseDTO responseDTO = new PaymentResponseDTO();
        responseDTO.setId(payment.getId());
        responseDTO.setPaymentId(payment.getPaymentId());
        responseDTO.setAppointmentId(payment.getAppointment().getId());
        responseDTO.setPatientId(payment.getPatient().getId());
        responseDTO.setAmount(payment.getAmount());
        responseDTO.setStatus(payment.getStatus());
        responseDTO.setMethod(payment.getMethod());
        responseDTO.setTransactionId(payment.getTransactionId());
        responseDTO.setPaymentDate(payment.getPaymentDate());
        responseDTO.setDescription(payment.getDescription());
        responseDTO.setInsuranceCoveredAmount(payment.getInsuranceCoveredAmount());
        responseDTO.setPatientPaidAmount(payment.getPatientPaidAmount());
        responseDTO.setCreatedAt(payment.getCreatedAt());
        return responseDTO;
    }
}

