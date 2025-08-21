package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.BedRequestDTO;
import com.ubaid.Auth_service.dto.BedResponseDTO;
import com.ubaid.Auth_service.entity.Bed;
import com.ubaid.Auth_service.entity.Patient;
import com.ubaid.Auth_service.entity.Room;
import com.ubaid.Auth_service.repository.BedRepository;
import com.ubaid.Auth_service.repository.PatientRepository;
import com.ubaid.Auth_service.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Service
@Transactional
public class BedService {

    @Autowired
    private BedRepository bedRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private PatientRepository patientRepository;

    public BedResponseDTO createBed(BedRequestDTO requestDTO) {
        Bed bed = new Bed();
        mapToBedEntity(bed, requestDTO);
        bed = bedRepository.save(bed);
        return mapToBedResponseDTO(bed);
    }

    public BedResponseDTO getBed(Long id) {
        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found"));
        return mapToBedResponseDTO(bed);
    }

    public BedResponseDTO updateBed(Long id, BedRequestDTO requestDTO) {
        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bed not found"));
        mapToBedEntity(bed, requestDTO);
        bed = bedRepository.save(bed);
        return mapToBedResponseDTO(bed);
    }

    public void deleteBed(Long id) {
        if (!bedRepository.existsById(id)) {
            throw new RuntimeException("Bed not found");
        }
        bedRepository.deleteById(id);
    }

    public List<BedResponseDTO> getAllBeds() {
        return bedRepository.findAll().stream()
                .map(this::mapToBedResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToBedEntity(Bed bed, BedRequestDTO requestDTO) {
        bed.setBedNumber(requestDTO.getBedNumber());
        Room room = roomRepository.findById(requestDTO.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));
        bed.setRoom(room);
        bed.setStatus(requestDTO.getStatus());
        if (requestDTO.getPatientId() != null) {
            Patient patient = patientRepository.findById(requestDTO.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));
            bed.setPatient(patient);
        }
        bed.setAdmissionDate(requestDTO.getAdmissionDate());
        bed.setDischargeDate(requestDTO.getDischargeDate());
    }

    private BedResponseDTO mapToBedResponseDTO(Bed bed) {
        BedResponseDTO responseDTO = new BedResponseDTO();
        responseDTO.setId(bed.getId());
        responseDTO.setBedNumber(bed.getBedNumber());
        responseDTO.setRoomId(bed.getRoom().getId());
        responseDTO.setStatus(bed.getStatus());
        responseDTO.setPatientId(bed.getPatient() != null ? bed.getPatient().getId() : null);
        responseDTO.setAdmissionDate(bed.getAdmissionDate());
        responseDTO.setDischargeDate(bed.getDischargeDate());
        return responseDTO;
    }
}
