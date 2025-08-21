package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.PrescriptionRequestDTO;
import com.ubaid.Auth_service.dto.PrescriptionResponseDTO;
import com.ubaid.Auth_service.entity.MedicalRecord;
import com.ubaid.Auth_service.entity.Prescription;
import com.ubaid.Auth_service.repository.MedicalRecordRepository;
import com.ubaid.Auth_service.repository.PrescriptionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    public PrescriptionResponseDTO createPrescription(PrescriptionRequestDTO requestDTO) {
        Prescription prescription = new Prescription();
        mapToPrescriptionEntity(prescription, requestDTO);
        prescription = prescriptionRepository.save(prescription);
        return mapToPrescriptionResponseDTO(prescription);
    }

    public PrescriptionResponseDTO getPrescription(Long id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        return mapToPrescriptionResponseDTO(prescription);
    }

    public PrescriptionResponseDTO updatePrescription(Long id, PrescriptionRequestDTO requestDTO) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        mapToPrescriptionEntity(prescription, requestDTO);
        prescription = prescriptionRepository.save(prescription);
        return mapToPrescriptionResponseDTO(prescription);
    }

    public void deletePrescription(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new RuntimeException("Prescription not found");
        }
        prescriptionRepository.deleteById(id);
    }

    public List<PrescriptionResponseDTO> getAllPrescriptions() {
        return prescriptionRepository.findAll().stream()
                .map(this::mapToPrescriptionResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToPrescriptionEntity(Prescription prescription, PrescriptionRequestDTO requestDTO) {
        prescription.setPrescriptionId(requestDTO.getPrescriptionId());
        MedicalRecord medicalRecord = medicalRecordRepository.findById(requestDTO.getMedicalRecordId())
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
        prescription.setMedicalRecord(medicalRecord);
        prescription.setMedicationName(requestDTO.getMedicationName());
        prescription.setDosage(requestDTO.getDosage());
        prescription.setFrequency(requestDTO.getFrequency());
        prescription.setDuration(requestDTO.getDuration());
        prescription.setInstructions(requestDTO.getInstructions());
        prescription.setStatus(requestDTO.getStatus());
        prescription.setPrescribedDate(requestDTO.getPrescribedDate());
    }

    private PrescriptionResponseDTO mapToPrescriptionResponseDTO(Prescription prescription) {
        PrescriptionResponseDTO responseDTO = new PrescriptionResponseDTO();
        responseDTO.setId(prescription.getId());
        responseDTO.setPrescriptionId(prescription.getPrescriptionId());
        responseDTO.setMedicalRecordId(prescription.getMedicalRecord().getId());
        responseDTO.setMedicationName(prescription.getMedicationName());
        responseDTO.setDosage(prescription.getDosage());
        responseDTO.setFrequency(prescription.getFrequency());
        responseDTO.setDuration(prescription.getDuration());
        responseDTO.setInstructions(prescription.getInstructions());
        responseDTO.setStatus(prescription.getStatus());
        responseDTO.setPrescribedDate(prescription.getPrescribedDate());
        return responseDTO;
    }
}

