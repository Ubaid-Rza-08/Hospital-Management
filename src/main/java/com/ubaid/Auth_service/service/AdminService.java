package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.AdminRequestDTO;
import com.ubaid.Auth_service.dto.AdminResponseDTO;
import com.ubaid.Auth_service.entity.Admin;
import com.ubaid.Auth_service.repository.AdminRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public AdminResponseDTO createAdmin(AdminRequestDTO requestDTO) {
        Admin admin = new Admin();
        mapToAdminEntity(admin, requestDTO);
        admin = adminRepository.save(admin);
        return mapToAdminResponseDTO(admin);
    }

    public AdminResponseDTO getAdmin(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        return mapToAdminResponseDTO(admin);
    }

    public AdminResponseDTO updateAdmin(Long id, AdminRequestDTO requestDTO) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        mapToAdminEntity(admin, requestDTO);
        admin = adminRepository.save(admin);
        return mapToAdminResponseDTO(admin);
    }

    public void deleteAdmin(Long id) {
        if (!adminRepository.existsById(id)) {
            throw new RuntimeException("Admin not found");
        }
        adminRepository.deleteById(id);
    }

    public List<AdminResponseDTO> getAllAdmins() {
        return adminRepository.findAll().stream()
                .map(this::mapToAdminResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToAdminEntity(Admin admin, AdminRequestDTO requestDTO) {
        admin.setAdminId(requestDTO.getAdminId());
        admin.setFirstName(requestDTO.getFirstName());
        admin.setLastName(requestDTO.getLastName());
        admin.setPhoneNumber(requestDTO.getPhoneNumber());
        admin.setDepartment(requestDTO.getDepartment());
        admin.setAdminLevel(requestDTO.getAdminLevel());
        admin.setActive(requestDTO.isActive());
    }

    private AdminResponseDTO mapToAdminResponseDTO(Admin admin) {
        AdminResponseDTO responseDTO = new AdminResponseDTO();
        responseDTO.setId(admin.getId());
        responseDTO.setUsername(admin.getUser().getUsername());
        responseDTO.setRoles(admin.getUser().getRoles());
        responseDTO.setAdminId(admin.getAdminId());
        responseDTO.setFirstName(admin.getFirstName());
        responseDTO.setLastName(admin.getLastName());
        responseDTO.setPhoneNumber(admin.getPhoneNumber());
        responseDTO.setDepartment(admin.getDepartment());
        responseDTO.setAdminLevel(admin.getAdminLevel());
        responseDTO.setActive(admin.isActive());
        responseDTO.setCreatedAt(admin.getCreatedAt());
        responseDTO.setUpdatedAt(admin.getUpdatedAt());
        return responseDTO;
    }
}
