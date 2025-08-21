package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.InsuranceRequestDTO;
import com.ubaid.Auth_service.dto.InsuranceResponseDTO;
import com.ubaid.Auth_service.entity.Insurance;
import com.ubaid.Auth_service.entity.Patient;
import com.ubaid.Auth_service.repository.InsuranceRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class InsuranceService {

    @Autowired
    private InsuranceRepository insuranceRepository;

    @Autowired
    private PatientRepository patientRepository;

    public InsuranceResponseDTO createInsurance(InsuranceRequestDTO requestDTO) {
        Insurance insurance = new Insurance();
        mapToInsuranceEntity(insurance, requestDTO);
        insurance = insuranceRepository.save(insurance);
        return mapToInsuranceResponseDTO(insurance);
    }

    public InsuranceResponseDTO getInsurance(Long id) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));
        return mapToInsuranceResponseDTO(insurance);
    }

    public InsuranceResponseDTO updateInsurance(Long id, InsuranceRequestDTO requestDTO) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insurance not found"));
        mapToInsuranceEntity(insurance, requestDTO);
        insurance = insuranceRepository.save(insurance);
        return mapToInsuranceResponseDTO(insurance);
    }

    public void deleteInsurance(Long id) {
        if (!insuranceRepository.existsById(id)) {
            throw new RuntimeException("Insurance not found");
        }
        insuranceRepository.deleteById(id);
    }

    public List<InsuranceResponseDTO> getAllInsurances() {
        return insuranceRepository.findAll().stream()
                .map(this::mapToInsuranceResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToInsuranceEntity(Insurance insurance, InsuranceRequestDTO requestDTO) {
        insurance.setInsuranceId(requestDTO.getInsuranceId());
        Patient patient = patientRepository.findById(requestDTO.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        insurance.setPatient(patient);
        insurance.setProviderName(requestDTO.getProviderName());
        insurance.setPolicyNumber(requestDTO.getPolicyNumber());
        insurance.setGroupNumber(requestDTO.getGroupNumber());
        insurance.setType(requestDTO.getType());
        insurance.setCoverageAmount(requestDTO.getCoverageAmount());
        insurance.setDeductibleAmount(requestDTO.getDeductibleAmount());
        insurance.setCopayAmount(requestDTO.getCopayAmount());
        insurance.setStartDate(requestDTO.getStartDate());
        insurance.setEndDate(requestDTO.getEndDate());
        insurance.setPrimary(requestDTO.isPrimary());
        insurance.setActive(requestDTO.isActive());
    }

    private InsuranceResponseDTO mapToInsuranceResponseDTO(Insurance insurance) {
        InsuranceResponseDTO responseDTO = new InsuranceResponseDTO();
        responseDTO.setId(insurance.getId());
        responseDTO.setInsuranceId(insurance.getInsuranceId());
        responseDTO.setPatientId(insurance.getPatient().getId());
        responseDTO.setProviderName(insurance.getProviderName());
        responseDTO.setPolicyNumber(insurance.getPolicyNumber());
        responseDTO.setGroupNumber(insurance.getGroupNumber());
        responseDTO.setType(insurance.getType());
        responseDTO.setCoverageAmount(insurance.getCoverageAmount());
        responseDTO.setDeductibleAmount(insurance.getDeductibleAmount());
        responseDTO.setCopayAmount(insurance.getCopayAmount());
        responseDTO.setStartDate(insurance.getStartDate());
        responseDTO.setEndDate(insurance.getEndDate());
        responseDTO.setPrimary(insurance.isPrimary());
        responseDTO.setActive(insurance.isActive());
        return responseDTO;
    }
}
