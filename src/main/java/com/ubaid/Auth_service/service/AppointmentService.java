package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.AppointmentRequestDTO;
import com.ubaid.Auth_service.dto.AppointmentResponseDTO;
import com.ubaid.Auth_service.entity.*;
import com.ubaid.Auth_service.repository.AppointmentRepository;
import com.ubaid.Auth_service.repository.DepartmentRepository;
import com.ubaid.Auth_service.repository.DoctorRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO) {
        Appointment appointment = new Appointment();
        mapToAppointmentEntity(appointment, requestDTO);
        appointment = appointmentRepository.save(appointment);
        return mapToAppointmentResponseDTO(appointment);
    }

    public AppointmentResponseDTO getAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        return mapToAppointmentResponseDTO(appointment);
    }

    public AppointmentResponseDTO updateAppointment(Long id, AppointmentRequestDTO requestDTO) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        mapToAppointmentEntity(appointment, requestDTO);
        appointment = appointmentRepository.save(appointment);
        return mapToAppointmentResponseDTO(appointment);
    }

    public void deleteAppointment(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Appointment not found");
        }
        appointmentRepository.deleteById(id);
    }

    public List<AppointmentResponseDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::mapToAppointmentResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToAppointmentEntity(Appointment appointment, AppointmentRequestDTO requestDTO) {
        appointment.setAppointmentId(requestDTO.getAppointmentId());
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        appointment.setPatient(patient);
        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        appointment.setDoctor(doctor);
        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        appointment.setDepartment(department);
        appointment.setAppointmentDate(requestDTO.getAppointmentDate());
        appointment.setAppointmentTime(requestDTO.getAppointmentTime());
        appointment.setStatus(requestDTO.getStatus());
        appointment.setType(requestDTO.getType());
        appointment.setReasonForVisit(requestDTO.getReasonForVisit());
        appointment.setNotes(requestDTO.getNotes());
        appointment.setEstimatedDuration(requestDTO.getEstimatedDuration());
    }

    private AppointmentResponseDTO mapToAppointmentResponseDTO(Appointment appointment) {
        AppointmentResponseDTO responseDTO = new AppointmentResponseDTO();
        responseDTO.setId(appointment.getId());
        responseDTO.setAppointmentId(appointment.getAppointmentId());
        responseDTO.setPatientId(appointment.getPatient().getId());
        responseDTO.setDoctorId(appointment.getDoctor().getId());
        responseDTO.setDepartmentId(appointment.getDepartment().getId());
        responseDTO.setAppointmentDate(appointment.getAppointmentDate());
        responseDTO.setAppointmentTime(appointment.getAppointmentTime());
        responseDTO.setStatus(appointment.getStatus());
        responseDTO.setType(appointment.getType());
        responseDTO.setReasonForVisit(appointment.getReasonForVisit());
        responseDTO.setNotes(appointment.getNotes());
        responseDTO.setEstimatedDuration(appointment.getEstimatedDuration());
        responseDTO.setCreatedAt(appointment.getCreatedAt());
        responseDTO.setUpdatedAt(appointment.getUpdatedAt());
        responseDTO.setMedicalRecordIds(appointment.getMedicalRecords().stream()
                .map(MedicalRecord::getId)
                .collect(Collectors.toSet()));
        responseDTO.setPaymentIds(appointment.getPayments().stream()
                .map(Payment::getId)
                .collect(Collectors.toSet()));
        responseDTO.setInvoiceIds(appointment.getInvoices().stream()
                .map(Invoice::getId)
                .collect(Collectors.toSet()));
        return responseDTO;
    }
}
