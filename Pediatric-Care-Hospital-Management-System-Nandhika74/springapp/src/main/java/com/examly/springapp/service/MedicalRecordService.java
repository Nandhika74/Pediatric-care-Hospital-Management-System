package com.examly.springapp.service;

import com.examly.springapp.model.MedicalRecord;
import com.examly.springapp.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    // Create / Save a medical record
    public MedicalRecord save(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }

    // Find a medical record by ID
    public MedicalRecord findById(Long id) {
        Optional<MedicalRecord> record = medicalRecordRepository.findById(id);
        if (record.isPresent()) {
            return record.get();
        }
        throw new RuntimeException("Medical record not found with id " + id);
    }

    // Update a medical record by ID
    public MedicalRecord update(Long id, MedicalRecord updatedRecord) {
        MedicalRecord existing = findById(id); // throws if not found
        existing.setDiagnosis(updatedRecord.getDiagnosis());
        existing.setPrescription(updatedRecord.getPrescription());
        existing.setPatient(updatedRecord.getPatient());
        return medicalRecordRepository.save(existing);
    }

    // Get all medical records for a patient
    public List<MedicalRecord> findByPatientId(Long patientId) {
        return medicalRecordRepository.findByPatientId(patientId);
    }
}
