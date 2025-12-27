package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import java.util.List;

public interface PatientService {
    Patient save(Patient patient);
    Patient findById(Long id);
    List<Patient> findAll();
    Patient update(Long id, Patient patient);
    void deleteById(Long id);
}
