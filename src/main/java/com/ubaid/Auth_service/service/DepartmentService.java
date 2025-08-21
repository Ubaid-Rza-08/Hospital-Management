package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.DepartmentRequestDTO;
import com.ubaid.Auth_service.dto.DepartmentResponseDTO;
import com.ubaid.Auth_service.entity.Department;
import com.ubaid.Auth_service.entity.Doctor;
import com.ubaid.Auth_service.repository.DepartmentRepository;
import com.ubaid.Auth_service.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO requestDTO) {
        Department department = new Department();
        mapToDepartmentEntity(department, requestDTO);
        department = departmentRepository.save(department);
        return mapToDepartmentResponseDTO(department);
    }

    public DepartmentResponseDTO getDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        return mapToDepartmentResponseDTO(department);
    }

    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO requestDTO) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        mapToDepartmentEntity(department, requestDTO);
        department = departmentRepository.save(department);
        return mapToDepartmentResponseDTO(department);
    }

    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new RuntimeException("Department not found");
        }
        departmentRepository.deleteById(id);
    }

    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(this::mapToDepartmentResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToDepartmentEntity(Department department, DepartmentRequestDTO requestDTO) {
        department.setDepartmentName(requestDTO.getDepartmentName());
        department.setDepartmentCode(requestDTO.getDepartmentCode());
        department.setDescription(requestDTO.getDescription());
        if (requestDTO.getHeadOfDepartmentId() != null) {
            Doctor head = doctorRepository.findById(requestDTO.getHeadOfDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Head of Department not found"));
            department.setHeadOfDepartment(head);
        }
        department.setLocation(requestDTO.getLocation());
        department.setContactNumber(requestDTO.getContactNumber());
        department.setActive(requestDTO.isActive());
        Set<Doctor> doctors = requestDTO.getDoctorIds().stream()
                .map(id -> doctorRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Doctor not found")))
                .collect(Collectors.toSet());
        department.setDoctors(doctors);
    }

    private DepartmentResponseDTO mapToDepartmentResponseDTO(Department department) {
        DepartmentResponseDTO responseDTO = new DepartmentResponseDTO();
        responseDTO.setId(department.getId());
        responseDTO.setDepartmentName(department.getDepartmentName());
        responseDTO.setDepartmentCode(department.getDepartmentCode());
        responseDTO.setDescription(department.getDescription());
        responseDTO.setHeadOfDepartmentId(department.getHeadOfDepartment() != null ? department.getHeadOfDepartment().getId() : null);
        responseDTO.setDoctorIds(department.getDoctors().stream()
                .map(Doctor::getId)
                .collect(Collectors.toSet()));
        responseDTO.setLocation(department.getLocation());
        responseDTO.setContactNumber(department.getContactNumber());
        responseDTO.setActive(department.isActive());
        responseDTO.setCreatedAt(department.getCreatedAt());
        responseDTO.setUpdatedAt(department.getUpdatedAt());
        return responseDTO;
    }
}
