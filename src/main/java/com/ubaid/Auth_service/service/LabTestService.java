package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.LabTestRequestDTO;
import com.ubaid.Auth_service.dto.LabTestResponseDTO;
import com.ubaid.Auth_service.entity.LabTest;
import com.ubaid.Auth_service.entity.MedicalRecord;
import com.ubaid.Auth_service.entity.Staff;
import com.ubaid.Auth_service.repository.LabTestRepository;
import com.ubaid.Auth_service.repository.MedicalRecordRepository;
import com.ubaid.Auth_service.repository.StaffRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class LabTestService {

    @Autowired
    private LabTestRepository labTestRepository;

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private StaffRepository staffRepository;

    public LabTestResponseDTO createLabTest(LabTestRequestDTO requestDTO) {
        LabTest labTest = new LabTest();
        mapToLabTestEntity(labTest, requestDTO);
        labTest = labTestRepository.save(labTest);
        return mapToLabTestResponseDTO(labTest);
    }

    public LabTestResponseDTO getLabTest(Long id) {
        LabTest labTest = labTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("LabTest not found"));
        return mapToLabTestResponseDTO(labTest);
    }

    public LabTestResponseDTO updateLabTest(Long id, LabTestRequestDTO requestDTO) {
        LabTest labTest = labTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("LabTest not found"));
        mapToLabTestEntity(labTest, requestDTO);
        labTest = labTestRepository.save(labTest);
        return mapToLabTestResponseDTO(labTest);
    }

    public void deleteLabTest(Long id) {
        if (!labTestRepository.existsById(id)) {
            throw new RuntimeException("LabTest not found");
        }
        labTestRepository.deleteById(id);
    }

    public List<LabTestResponseDTO> getAllLabTests() {
        return labTestRepository.findAll().stream()
                .map(this::mapToLabTestResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToLabTestEntity(LabTest labTest, LabTestRequestDTO requestDTO) {
        labTest.setTestId(requestDTO.getTestId());
        MedicalRecord medicalRecord = medicalRecordRepository.findById(requestDTO.getMedicalRecordId())
                .orElseThrow(() -> new RuntimeException("MedicalRecord not found"));
        labTest.setMedicalRecord(medicalRecord);
        labTest.setTestName(requestDTO.getTestName());
        labTest.setTestType(requestDTO.getTestType());
        labTest.setStatus(requestDTO.getStatus());
        labTest.setOrderedDate(requestDTO.getOrderedDate());
        labTest.setCompletedDate(requestDTO.getCompletedDate());
        labTest.setResults(requestDTO.getResults());
        labTest.setNormalRange(requestDTO.getNormalRange());
        if (requestDTO.getLabTechnicianId() != null) {
            Staff labTechnician = staffRepository.findById(requestDTO.getLabTechnicianId())
                    .orElseThrow(() -> new RuntimeException("LabTechnician not found"));
            labTest.setLabTechnician(labTechnician);
        }
    }

    private LabTestResponseDTO mapToLabTestResponseDTO(LabTest labTest) {
        LabTestResponseDTO responseDTO = new LabTestResponseDTO();
        responseDTO.setId(labTest.getId());
        responseDTO.setTestId(labTest.getTestId());
        responseDTO.setMedicalRecordId(labTest.getMedicalRecord().getId());
        responseDTO.setTestName(labTest.getTestName());
        responseDTO.setTestType(labTest.getTestType());
        responseDTO.setStatus(labTest.getStatus());
        responseDTO.setOrderedDate(labTest.getOrderedDate());
        responseDTO.setCompletedDate(labTest.getCompletedDate());
        responseDTO.setResults(labTest.getResults());
        responseDTO.setNormalRange(labTest.getNormalRange());
        responseDTO.setLabTechnicianId(labTest.getLabTechnician() != null ? labTest.getLabTechnician().getId() : null);
        return responseDTO;
    }
}

