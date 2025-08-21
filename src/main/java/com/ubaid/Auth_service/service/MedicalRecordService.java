package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.MedicalRecordRequestDTO;
import com.ubaid.Auth_service.dto.MedicalRecordResponseDTO;
import com.ubaid.Auth_service.entity.*;
import com.ubaid.Auth_service.repository.AppointmentRepository;
import com.ubaid.Auth_service.repository.DoctorRepository;
import com.ubaid.Auth_service.repository.MedicalRecordRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    public MedicalRecordResponseDTO createMedicalRecord(MedicalRecordRequestDTO requestDTO) {
        MedicalRecord medicalRecord = new MedicalRecord();
        mapToMedicalRecordEntity(medicalRecord, requestDTO);
        medicalRecord = medicalRecordRepository.save(medicalRecord);
        return mapToMedicalRecordResponseDTO(medicalRecord);
    }

    public MedicalRecordResponseDTO getMedicalRecord(Long id) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
        return mapToMedicalRecordResponseDTO(medicalRecord);
    }

    public MedicalRecordResponseDTO updateMedicalRecord(Long id, MedicalRecordRequestDTO requestDTO) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
        mapToMedicalRecordEntity(medicalRecord, requestDTO);
        medicalRecord = medicalRecordRepository.save(medicalRecord);
        return mapToMedicalRecordResponseDTO(medicalRecord);
    }

    public void deleteMedicalRecord(Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            throw new RuntimeException("MedicalRecord not found");
        }
        medicalRecordRepository.deleteById(id);
    }

    public List<MedicalRecordResponseDTO> getAllMedicalRecords() {
        return medicalRecordRepository.findAll().stream()
                .map(this::mapToMedicalRecordResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToMedicalRecordEntity(MedicalRecord medicalRecord, MedicalRecordRequestDTO requestDTO) {
        medicalRecord.setRecordId(requestDTO.getRecordId());
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        medicalRecord.setPatient(patient);
        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        medicalRecord.setDoctor(doctor);
        Appointment appointment = appointmentRepository.findById(requestDTO.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        medicalRecord.setAppointment(appointment);
        medicalRecord.setVisitDate(requestDTO.getVisitDate());
        medicalRecord.setDiagnosis(requestDTO.getDiagnosis());
        medicalRecord.setSymptoms(requestDTO.getSymptoms());
        medicalRecord.setTreatmentPlan(requestDTO.getTreatmentPlan());
        medicalRecord.setNotes(requestDTO.getNotes());
        medicalRecord.setFollowUpRequired(requestDTO.isFollowUpRequired());
        medicalRecord.setFollowUpDate(requestDTO.getFollowUpDate());
    }

    private MedicalRecordResponseDTO mapToMedicalRecordResponseDTO(MedicalRecord medicalRecord) {
        MedicalRecordResponseDTO responseDTO = new MedicalRecordResponseDTO();
        responseDTO.setId(medicalRecord.getId());
        responseDTO.setRecordId(medicalRecord.getRecordId());
        responseDTO.setPatientId(medicalRecord.getPatient().getId());
        responseDTO.setDoctorId(medicalRecord.getDoctor().getId());
        responseDTO.setAppointmentId(medicalRecord.getAppointment().getId());
        responseDTO.setVisitDate(medicalRecord.getVisitDate());
        responseDTO.setDiagnosis(medicalRecord.getDiagnosis());
        responseDTO.setSymptoms(medicalRecord.getSymptoms());
        responseDTO.setTreatmentPlan(medicalRecord.getTreatmentPlan());
        responseDTO.setNotes(medicalRecord.getNotes());
        responseDTO.setFollowUpRequired(medicalRecord.isFollowUpRequired());
        responseDTO.setFollowUpDate(medicalRecord.getFollowUpDate());
        responseDTO.setCreatedAt(medicalRecord.getCreatedAt());
        responseDTO.setUpdatedAt(medicalRecord.getUpdatedAt());
        responseDTO.setPrescriptionIds(medicalRecord.getPrescriptions().stream()
                .map(Prescription::getId)
                .collect(Collectors.toSet()));
        responseDTO.setLabTestIds(medicalRecord.getLabTests().stream()
                .map(LabTest::getId)
                .collect(Collectors.toSet()));
        return responseDTO;
    }
}
