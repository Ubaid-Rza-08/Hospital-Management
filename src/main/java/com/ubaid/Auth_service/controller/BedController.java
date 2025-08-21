package com.ubaid.Auth_service.controller;

import com.ubaid.Auth_service.dto.BedRequestDTO;
import com.ubaid.Auth_service.dto.BedResponseDTO;
import com.ubaid.Auth_service.service.BedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/beds")
public class BedController {

    @Autowired
    private BedService bedService;

    @PostMapping
    public ResponseEntity<BedResponseDTO> createBed(@RequestBody BedRequestDTO requestDTO) {
        BedResponseDTO responseDTO = bedService.createBed(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BedResponseDTO> getBed(@PathVariable Long id) {
        BedResponseDTO responseDTO = bedService.getBed(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BedResponseDTO> updateBed(@PathVariable Long id, @RequestBody BedRequestDTO requestDTO) {
        BedResponseDTO responseDTO = bedService.updateBed(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBed(@PathVariable Long id) {
        bedService.deleteBed(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<BedResponseDTO>> getAllBeds() {
        List<BedResponseDTO> beds = bedService.getAllBeds();
        return ResponseEntity.ok(beds);
    }
}
