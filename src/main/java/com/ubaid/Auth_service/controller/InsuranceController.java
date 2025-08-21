package com.ubaid.Auth_service.controller;
import com.ubaid.Auth_service.dto.InsuranceRequestDTO;
import com.ubaid.Auth_service.dto.InsuranceResponseDTO;
import com.ubaid.Auth_service.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/insurances")
public class InsuranceController {

    @Autowired
    private InsuranceService insuranceService;

    @PostMapping
    public ResponseEntity<InsuranceResponseDTO> createInsurance(@RequestBody InsuranceRequestDTO requestDTO) {
        InsuranceResponseDTO responseDTO = insuranceService.createInsurance(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceResponseDTO> getInsurance(@PathVariable Long id) {
        InsuranceResponseDTO responseDTO = insuranceService.getInsurance(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsuranceResponseDTO> updateInsurance(@PathVariable Long id, @RequestBody InsuranceRequestDTO requestDTO) {
        InsuranceResponseDTO responseDTO = insuranceService.updateInsurance(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInsurance(@PathVariable Long id) {
        insuranceService.deleteInsurance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<InsuranceResponseDTO>> getAllInsurances() {
        List<InsuranceResponseDTO> insurances = insuranceService.getAllInsurances();
        return ResponseEntity.ok(insurances);
    }
}
