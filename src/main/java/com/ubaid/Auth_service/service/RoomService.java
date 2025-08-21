package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.RoomRequestDTO;
import com.ubaid.Auth_service.dto.RoomResponseDTO;
import com.ubaid.Auth_service.entity.Bed;
import com.ubaid.Auth_service.entity.Department;
import com.ubaid.Auth_service.entity.Room;
import com.ubaid.Auth_service.repository.DepartmentRepository;
import com.ubaid.Auth_service.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public RoomResponseDTO createRoom(RoomRequestDTO requestDTO) {
        Room room = new Room();
        mapToRoomEntity(room, requestDTO);
        room = roomRepository.save(room);
        return mapToRoomResponseDTO(room);
    }

    public RoomResponseDTO getRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        return mapToRoomResponseDTO(room);
    }

    public RoomResponseDTO updateRoom(Long id, RoomRequestDTO requestDTO) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        mapToRoomEntity(room, requestDTO);
        room = roomRepository.save(room);
        return mapToRoomResponseDTO(room);
    }

    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new RuntimeException("Room not found");
        }
        roomRepository.deleteById(id);
    }

    public List<RoomResponseDTO> getAllRooms() {
        return roomRepository.findAll().stream()
                .map(this::mapToRoomResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToRoomEntity(Room room, RoomRequestDTO requestDTO) {
        room.setRoomNumber(requestDTO.getRoomNumber());
        room.setType(requestDTO.getType());
        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        room.setDepartment(department);
        room.setCapacity(requestDTO.getCapacity());
        room.setAvailable(requestDTO.isAvailable());
        room.setFloorNumber(requestDTO.getFloorNumber());
        room.setAmenities(requestDTO.getAmenities());
        room.setDailyRate(requestDTO.getDailyRate());
    }

    private RoomResponseDTO mapToRoomResponseDTO(Room room) {
        RoomResponseDTO responseDTO = new RoomResponseDTO();
        responseDTO.setId(room.getId());
        responseDTO.setRoomNumber(room.getRoomNumber());
        responseDTO.setType(room.getType());
        responseDTO.setDepartmentId(room.getDepartment().getId());
        responseDTO.setCapacity(room.getCapacity());
        responseDTO.setAvailable(room.isAvailable());
        responseDTO.setFloorNumber(room.getFloorNumber());
        responseDTO.setAmenities(room.getAmenities());
        responseDTO.setDailyRate(room.getDailyRate());
        responseDTO.setBedIds(room.getBeds().stream()
                .map(Bed::getId)
                .collect(Collectors.toSet()));
        return responseDTO;
    }
}

