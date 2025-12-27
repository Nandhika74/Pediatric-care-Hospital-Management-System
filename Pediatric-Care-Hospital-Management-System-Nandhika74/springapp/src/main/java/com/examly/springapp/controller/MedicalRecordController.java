package com.examly.springapp.controller;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.service.MedicalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicalrecords") // 
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @PostMapping
    public ResponseEntity<MedicalRecord> addMedicalRecord(@RequestBody MedicalRecord record) {
        MedicalRecord savedRecord = medicalRecordService.save(record);
        return ResponseEntity.status(201).body(savedRecord);
    }

    // Get a record by ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicalRecord> getMedicalRecord(@PathVariable Long id) {
        MedicalRecord record = medicalRecordService.findById(id);
        return ResponseEntity.ok(record);
    }

    // Update a record by ID
    @PutMapping("/{id}")
    public ResponseEntity<MedicalRecord> updateMedicalRecord(@PathVariable Long id, @RequestBody MedicalRecord record) {
        MedicalRecord updated = medicalRecordService.update(id, record);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getMedicalRecordsByPatient(@PathVariable Long patientId) {
        List<MedicalRecord> records = medicalRecordService.findByPatientId(patientId);
        if (records.isEmpty()) {
            return ResponseEntity.status(204).body("No medical records found");
        }
        return ResponseEntity.ok(records);
    }

}
