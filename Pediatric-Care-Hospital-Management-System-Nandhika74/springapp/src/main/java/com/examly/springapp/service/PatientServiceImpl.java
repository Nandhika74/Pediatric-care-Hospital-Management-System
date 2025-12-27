package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Override
    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }
    
    @Override
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }
    
    @Override
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }
    
    @Override
    public Patient update(Long id, Patient patient) {
        Patient existing = patientRepository.findById(id).orElseThrow();
        existing.setName(patient.getName());
        existing.setEmail(patient.getEmail());
        existing.setPhone(patient.getPhone());
        existing.setAddress(patient.getAddress());
        existing.setAge(patient.getAge());
        return patientRepository.save(existing);
    }
    
    @Override
    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }
}
