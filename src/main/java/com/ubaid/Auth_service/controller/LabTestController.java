package com.ubaid.Auth_service.controller;
import com.ubaid.Auth_service.dto.LabTestRequestDTO;
import com.ubaid.Auth_service.dto.LabTestResponseDTO;
import com.ubaid.Auth_service.service.LabTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/lab-tests")
public class LabTestController {

    @Autowired
    private LabTestService labTestService;

    @PostMapping
    public ResponseEntity<LabTestResponseDTO> createLabTest(@RequestBody LabTestRequestDTO requestDTO) {
        LabTestResponseDTO responseDTO = labTestService.createLabTest(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabTestResponseDTO> getLabTest(@PathVariable Long id) {
        LabTestResponseDTO responseDTO = labTestService.getLabTest(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabTestResponseDTO> updateLabTest(@PathVariable Long id, @RequestBody LabTestRequestDTO requestDTO) {
        LabTestResponseDTO responseDTO = labTestService.updateLabTest(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLabTest(@PathVariable Long id) {
        labTestService.deleteLabTest(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<LabTestResponseDTO>> getAllLabTests() {
        List<LabTestResponseDTO> labTests = labTestService.getAllLabTests();
        return ResponseEntity.ok(labTests);
    }
}
