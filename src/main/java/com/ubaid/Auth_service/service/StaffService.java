package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.StaffRequestDTO;
import com.ubaid.Auth_service.dto.StaffResponseDTO;
import com.ubaid.Auth_service.entity.Department;
import com.ubaid.Auth_service.entity.LabTest;
import com.ubaid.Auth_service.entity.Staff;
import com.ubaid.Auth_service.repository.DepartmentRepository;
import com.ubaid.Auth_service.repository.StaffRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public StaffResponseDTO createStaff(StaffRequestDTO requestDTO) {
        Staff staff = new Staff();
        mapToStaffEntity(staff, requestDTO);
        staff = staffRepository.save(staff);
        return mapToStaffResponseDTO(staff);
    }

    public StaffResponseDTO getStaff(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found"));
        return mapToStaffResponseDTO(staff);
    }

    public StaffResponseDTO updateStaff(Long id, StaffRequestDTO requestDTO) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found"));
        mapToStaffEntity(staff, requestDTO);
        staff = staffRepository.save(staff);
        return mapToStaffResponseDTO(staff);
    }

    public void deleteStaff(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new RuntimeException("Staff not found");
        }
        staffRepository.deleteById(id);
    }

    public List<StaffResponseDTO> getAllStaff() {
        return staffRepository.findAll().stream()
                .map(this::mapToStaffResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToStaffEntity(Staff staff, StaffRequestDTO requestDTO) {
        staff.setStaffId(requestDTO.getStaffId());
        staff.setFirstName(requestDTO.getFirstName());
        staff.setLastName(requestDTO.getLastName());
        staff.setEmail(requestDTO.getEmail());
        staff.setPhoneNumber(requestDTO.getPhoneNumber());
        staff.setRole(requestDTO.getRole());
        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        staff.setDepartment(department);
        staff.setHireDate(requestDTO.getHireDate());
        staff.setSalary(requestDTO.getSalary());
        staff.setActive(requestDTO.isActive());
        staff.setStreetAddress(requestDTO.getStreetAddress());
        staff.setCity(requestDTO.getCity());
        staff.setState(requestDTO.getState());
        staff.setPostalCode(requestDTO.getPostalCode());
        staff.setCountry(requestDTO.getCountry());
    }

    private StaffResponseDTO mapToStaffResponseDTO(Staff staff) {
        StaffResponseDTO responseDTO = new StaffResponseDTO();
        responseDTO.setId(staff.getId());
        responseDTO.setStaffId(staff.getStaffId());
        responseDTO.setFirstName(staff.getFirstName());
        responseDTO.setLastName(staff.getLastName());
        responseDTO.setEmail(staff.getEmail());
        responseDTO.setPhoneNumber(staff.getPhoneNumber());
        responseDTO.setRole(staff.getRole());
        responseDTO.setDepartmentId(staff.getDepartment().getId());
        responseDTO.setHireDate(staff.getHireDate());
        responseDTO.setSalary(staff.getSalary());
        responseDTO.setActive(staff.isActive());
        responseDTO.setStreetAddress(staff.getStreetAddress());
        responseDTO.setCity(staff.getCity());
        responseDTO.setState(staff.getState());
        responseDTO.setPostalCode(staff.getPostalCode());
        responseDTO.setCountry(staff.getCountry());
        responseDTO.setLabTestIds(staff.getLabTests().stream()
                .map(LabTest::getId)
                .collect(Collectors.toSet()));
        return responseDTO;
    }
}
