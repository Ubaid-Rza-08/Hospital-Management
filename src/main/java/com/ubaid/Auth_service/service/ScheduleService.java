package com.ubaid.Auth_service.service;
import com.ubaid.Auth_service.dto.ScheduleRequestDTO;
import com.ubaid.Auth_service.dto.ScheduleResponseDTO;
import com.ubaid.Auth_service.entity.Doctor;
import com.ubaid.Auth_service.entity.Schedule;
import com.ubaid.Auth_service.repository.DoctorRepository;
import com.ubaid.Auth_service.repository.ScheduleRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Transactional
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public ScheduleResponseDTO createSchedule(ScheduleRequestDTO requestDTO) {
        Schedule schedule = new Schedule();
        mapToScheduleEntity(schedule, requestDTO);
        schedule = scheduleRepository.save(schedule);
        return mapToScheduleResponseDTO(schedule);
    }

    public ScheduleResponseDTO getSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
        return mapToScheduleResponseDTO(schedule);
    }

    public ScheduleResponseDTO updateSchedule(Long id, ScheduleRequestDTO requestDTO) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
        mapToScheduleEntity(schedule, requestDTO);
        schedule = scheduleRepository.save(schedule);
        return mapToScheduleResponseDTO(schedule);
    }

    public void deleteSchedule(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new RuntimeException("Schedule not found");
        }
        scheduleRepository.deleteById(id);
    }

    public List<ScheduleResponseDTO> getAllSchedules() {
        return scheduleRepository.findAll().stream()
                .map(this::mapToScheduleResponseDTO)
                .collect(Collectors.toList());
    }

    private void mapToScheduleEntity(Schedule schedule, ScheduleRequestDTO requestDTO) {
        Doctor doctor = doctorRepository.findById(requestDTO.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        schedule.setDoctor(doctor);
        schedule.setDayOfWeek(requestDTO.getDayOfWeek());
        schedule.setStartTime(requestDTO.getStartTime());
        schedule.setEndTime(requestDTO.getEndTime());
        schedule.setAvailable(requestDTO.isAvailable());
        schedule.setSlotDuration(requestDTO.getSlotDuration());
    }

    private ScheduleResponseDTO mapToScheduleResponseDTO(Schedule schedule) {
        ScheduleResponseDTO responseDTO = new ScheduleResponseDTO();
        responseDTO.setId(schedule.getId());
        responseDTO.setDoctorId(schedule.getDoctor().getId());
        responseDTO.setDayOfWeek(schedule.getDayOfWeek());
        responseDTO.setStartTime(schedule.getStartTime());
        responseDTO.setEndTime(schedule.getEndTime());
        responseDTO.setAvailable(schedule.isAvailable());
        responseDTO.setSlotDuration(schedule.getSlotDuration());
        return responseDTO;
    }
}

