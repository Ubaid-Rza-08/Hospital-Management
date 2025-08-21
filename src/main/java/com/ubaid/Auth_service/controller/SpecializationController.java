package com.ubaid.Auth_service.controller;
import com.ubaid.Auth_service.dto.SpecializationRequestDTO;
import com.ubaid.Auth_service.dto.SpecializationResponseDTO;
import com.ubaid.Auth_service.service.SpecializationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/specializations")
public class SpecializationController {

    @Autowired
    private SpecializationService specializationService;

    @PostMapping
    public ResponseEntity<SpecializationResponseDTO> createSpecialization(@RequestBody SpecializationRequestDTO requestDTO) {
        SpecializationResponseDTO responseDTO = specializationService.createSpecialization(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpecializationResponseDTO> getSpecialization(@PathVariable Long id) {
        SpecializationResponseDTO responseDTO = specializationService.getSpecialization(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpecializationResponseDTO> updateSpecialization(@PathVariable Long id, @RequestBody SpecializationRequestDTO requestDTO) {
        SpecializationResponseDTO responseDTO = specializationService.updateSpecialization(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpecialization(@PathVariable Long id) {
        specializationService.deleteSpecialization(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<SpecializationResponseDTO>> getAllSpecializations() {
        List<SpecializationResponseDTO> specializations = specializationService.getAllSpecializations();
        return ResponseEntity.ok(specializations);
    }
}
