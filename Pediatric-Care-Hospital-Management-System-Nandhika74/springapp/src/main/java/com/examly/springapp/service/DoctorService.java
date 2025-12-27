package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Doctor;

public interface DoctorService {

    Doctor addDoctor(Doctor doctor);

    Doctor getDoctorById(Long id);

    List<Doctor> getAllDoctors();

    Doctor updateDoctor(Long id, Doctor doctor);

    void deleteDoctor(Long id);
}
