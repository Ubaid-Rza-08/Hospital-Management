package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.DoctorRequestDTO;
import com.ubaid.Auth_service.dto.DoctorResponseDTO;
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
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {
        Doctor doctor = new Doctor();
        mapToDoctorEntity(doctor, requestDTO);
        doctor = doctorRepository.save(doctor);
        return mapToDoctorResponseDTO(doctor);
    }

    public DoctorResponseDTO getDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        return mapToDoctorResponseDTO(doctor);
    }

    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        mapToDoctorEntity(doctor, requestDTO);
        doctor = doctorRepository.save(doctor);
        return mapToDoctorResponseDTO(doctor);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Doctor not found");
        }
        doctorRepository.deleteById(id);
    }

    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::mapToDoctorResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToDoctorEntity(Doctor doctor, DoctorRequestDTO requestDTO) {
        doctor.setDoctorId(requestDTO.getDoctorId());
        doctor.setFirstName(requestDTO.getFirstName());
        doctor.setLastName(requestDTO.getLastName());
        doctor.setPhoneNumber(requestDTO.getPhoneNumber());
        doctor.setLicenseNumber(requestDTO.getLicenseNumber());
        doctor.setSpecialization(requestDTO.getSpecialization());
        doctor.setQualification(requestDTO.getQualification());
        doctor.setExperienceYears(requestDTO.getExperienceYears());
        doctor.setConsultationFee(requestDTO.getConsultationFee());
        doctor.setAvailable(requestDTO.isAvailable());
        doctor.setActive(requestDTO.isActive());
        Set<Department> departments = requestDTO.getDepartmentIds().stream()
                .map(id -> departmentRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Department not found")))
                .collect(Collectors.toSet());
        doctor.setDepartments(departments);
    }

    private DoctorResponseDTO mapToDoctorResponseDTO(Doctor doctor) {
        DoctorResponseDTO responseDTO = new DoctorResponseDTO();
        responseDTO.setId(doctor.getId());
        responseDTO.setUsername(doctor.getUser().getUsername());
        responseDTO.setRoles(doctor.getUser().getRoles());
        responseDTO.setDoctorId(doctor.getDoctorId());
        responseDTO.setFirstName(doctor.getFirstName());
        responseDTO.setLastName(doctor.getLastName());
        responseDTO.setPhoneNumber(doctor.getPhoneNumber());
        responseDTO.setLicenseNumber(doctor.getLicenseNumber());
        responseDTO.setSpecialization(doctor.getSpecialization());
        responseDTO.setQualification(doctor.getQualification());
        responseDTO.setExperienceYears(doctor.getExperienceYears());
        responseDTO.setConsultationFee(doctor.getConsultationFee());
        responseDTO.setAvailable(doctor.isAvailable());
        responseDTO.setDepartmentIds(doctor.getDepartments().stream()
                .map(Department::getId)
                .collect(Collectors.toSet()));
        responseDTO.setActive(doctor.isActive());
        responseDTO.setCreatedAt(doctor.getCreatedAt());
        responseDTO.setUpdatedAt(doctor.getUpdatedAt());
        return responseDTO;
    }
}
