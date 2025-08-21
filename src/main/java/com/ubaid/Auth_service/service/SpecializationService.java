package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.SpecializationRequestDTO;
import com.ubaid.Auth_service.dto.SpecializationResponseDTO;
import com.ubaid.Auth_service.entity.Department;
import com.ubaid.Auth_service.entity.Specialization;
import com.ubaid.Auth_service.repository.DepartmentRepository;
import com.ubaid.Auth_service.repository.SpecializationRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class SpecializationService {

    @Autowired
    private SpecializationRepository specializationRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public SpecializationResponseDTO createSpecialization(SpecializationRequestDTO requestDTO) {
        Specialization specialization = new Specialization();
        mapToSpecializationEntity(specialization, requestDTO);
        specialization = specializationRepository.save(specialization);
        return mapToSpecializationResponseDTO(specialization);
    }

    public SpecializationResponseDTO getSpecialization(Long id) {
        Specialization specialization = specializationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Specialization not found"));
        return mapToSpecializationResponseDTO(specialization);
    }

    public SpecializationResponseDTO updateSpecialization(Long id, SpecializationRequestDTO requestDTO) {
        Specialization specialization = specializationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Specialization not found"));
        mapToSpecializationEntity(specialization, requestDTO);
        specialization = specializationRepository.save(specialization);
        return mapToSpecializationResponseDTO(specialization);
    }

    public void deleteSpecialization(Long id) {
        if (!specializationRepository.existsById(id)) {
            throw new RuntimeException("Specialization not found");
        }
        specializationRepository.deleteById(id);
    }

    public List<SpecializationResponseDTO> getAllSpecializations() {
        return specializationRepository.findAll().stream()
                .map(this::mapToSpecializationResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToSpecializationEntity(Specialization specialization, SpecializationRequestDTO requestDTO) {
        specialization.setSpecializationName(requestDTO.getSpecializationName());
        specialization.setSpecializationCode(requestDTO.getSpecializationCode());
        specialization.setDescription(requestDTO.getDescription());
        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        specialization.setDepartment(department);
    }

    private SpecializationResponseDTO mapToSpecializationResponseDTO(Specialization specialization) {
        SpecializationResponseDTO responseDTO = new SpecializationResponseDTO();
        responseDTO.setId(specialization.getId());
        responseDTO.setSpecializationName(specialization.getSpecializationName());
        responseDTO.setSpecializationCode(specialization.getSpecializationCode());
        responseDTO.setDescription(specialization.getDescription());
        responseDTO.setDepartmentId(specialization.getDepartment().getId());
        return responseDTO;
    }
}

