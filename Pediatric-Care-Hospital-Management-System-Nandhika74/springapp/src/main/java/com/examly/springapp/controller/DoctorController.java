package com.examly.springapp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.addDoctor(doctor);
        return new ResponseEntity<>(savedDoctor, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();

        if (doctors == null || doctors.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }

        return ResponseEntity.ok(doctors); // 200 OK
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return ResponseEntity.ok(doctor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.ok().build();
    }

  
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Map<String, Object>> getDoctorsByPage(
            @PathVariable int page,
            @PathVariable int size) {

        List<Doctor> allDoctors = doctorService.getAllDoctors();

        int start = page * size;
        int end = Math.min(start + size, allDoctors.size());

        List<Doctor> content = (start >= allDoctors.size())
                ? List.of()
                : allDoctors.subList(start, end);

        Map<String, Object> sort = new HashMap<>();
        sort.put("sorted", false);
        sort.put("unsorted", true);
        sort.put("empty", true);

        Map<String, Object> pageable = new HashMap<>();
        pageable.put("pageNumber", page);
        pageable.put("pageSize", size);
        pageable.put("sort", sort);

        Map<String, Object> response = new HashMap<>();
        response.put("content", content);
        response.put("pageable", pageable);
        response.put("totalElements", allDoctors.size());
        response.put("totalPages",
                size == 0 ? 1 : (int) Math.ceil((double) allDoctors.size() / size));

        return ResponseEntity.ok(response);
    }
}
