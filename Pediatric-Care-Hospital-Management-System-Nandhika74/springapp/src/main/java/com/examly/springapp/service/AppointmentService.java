package com.examly.springapp.service;

import com.examly.springapp.model.Appointment;
import java.util.List;

public interface AppointmentService {
    Appointment save(Appointment appointment);
    Appointment findById(Long id);
    Appointment update(Long id, Appointment appointment);
    List<Appointment> findByStatus(String status);
}
