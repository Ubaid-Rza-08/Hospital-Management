package com.ubaid.Auth_service.service;

import com.ubaid.Auth_service.dto.PatientRequestDTO;
import com.ubaid.Auth_service.dto.PatientResponseDTO;
import com.ubaid.Auth_service.entity.Patient;
import com.ubaid.Auth_service.repository.PatientRepository;
import com.ubaid.Auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private UserRepository userRepository;

    public PatientResponseDTO createPatient(PatientRequestDTO requestDTO) {
        Patient patient = new Patient();
        mapToPatientEntity(patient, requestDTO);
        patient = patientRepository.save(patient);
        return mapToPatientResponseDTO(patient);
    }

    public PatientResponseDTO getPatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return mapToPatientResponseDTO(patient);
    }

    public PatientResponseDTO updatePatient(Long id, PatientRequestDTO requestDTO) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        mapToPatientEntity(patient, requestDTO);
        patient = patientRepository.save(patient);
        return mapToPatientResponseDTO(patient);
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new RuntimeException("Patient not found");
        }
        patientRepository.deleteById(id);
    }

    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll().stream()
                .map(this::mapToPatientResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToPatientEntity(Patient patient, PatientRequestDTO requestDTO) {
        patient.setPatientId(requestDTO.getPatientId());
        patient.setFirstName(requestDTO.getFirstName());
        patient.setLastName(requestDTO.getLastName());
        patient.setPhoneNumber(requestDTO.getPhoneNumber());
        patient.setDateOfBirth(requestDTO.getDateOfBirth());
        patient.setGender(requestDTO.getGender());
        patient.setBloodGroup(requestDTO.getBloodGroup());
        patient.setEmergencyContact(requestDTO.getEmergencyContact());
        patient.setEmergencyContactRelation(requestDTO.getEmergencyContactRelation());
        patient.setStreetAddress(requestDTO.getStreetAddress());
        patient.setCity(requestDTO.getCity());
        patient.setState(requestDTO.getState());
        patient.setPostalCode(requestDTO.getPostalCode());
        patient.setCountry(requestDTO.getCountry());
        patient.setActive(requestDTO.isActive());
    }

    private PatientResponseDTO mapToPatientResponseDTO(Patient patient) {
        PatientResponseDTO responseDTO = new PatientResponseDTO();
        responseDTO.setId(patient.getId());
        responseDTO.setUsername(patient.getUser().getUsername());
        responseDTO.setRoles(patient.getUser().getRoles());
        responseDTO.setPatientId(patient.getPatientId());
        responseDTO.setFirstName(patient.getFirstName());
        responseDTO.setLastName(patient.getLastName());
        responseDTO.setPhoneNumber(patient.getPhoneNumber());
        responseDTO.setDateOfBirth(patient.getDateOfBirth());
        responseDTO.setGender(patient.getGender());
        responseDTO.setBloodGroup(patient.getBloodGroup());
        responseDTO.setEmergencyContact(patient.getEmergencyContact());
        responseDTO.setEmergencyContactRelation(patient.getEmergencyContactRelation());
        responseDTO.setStreetAddress(patient.getStreetAddress());
        responseDTO.setCity(patient.getCity());
        responseDTO.setState(patient.getState());
        responseDTO.setPostalCode(patient.getPostalCode());
        responseDTO.setCountry(patient.getCountry());
        responseDTO.setActive(patient.isActive());
        responseDTO.setCreatedAt(patient.getCreatedAt());
        responseDTO.setUpdatedAt(patient.getUpdatedAt());
        return responseDTO;
    }
}
