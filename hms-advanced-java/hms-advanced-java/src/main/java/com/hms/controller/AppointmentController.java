package com.hms.controller;

import com.hms.*;
import com.hms.repo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentRepository repo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;

    public AppointmentController(AppointmentRepository repo, PatientRepository patientRepo, DoctorRepository doctorRepo){
        this.repo = repo; this.patientRepo = patientRepo; this.doctorRepo = doctorRepo;
    }

    @PostMapping
    public ResponseEntity<Appointment> create(@RequestParam Long patientId,
                                              @RequestParam Long doctorId,
                                              @RequestParam String dateTime) {
        Patient p = patientRepo.findById(patientId).orElse(null);
        Doctor d = doctorRepo.findById(doctorId).orElse(null);
        if(p==null || d==null) return ResponseEntity.badRequest().build();
        Appointment a = new Appointment();
        a.setPatient(p);
        a.setDoctor(d);
        a.setDateTime(LocalDateTime.parse(dateTime)); // ISO-8601
        a.setStatus("SCHEDULED");
        return ResponseEntity.ok(repo.save(a));
    }

    @GetMapping
    public List<Appointment> all(){ return repo.findAll(); }

    @PutMapping("/{id}/status")
    public ResponseEntity<Appointment> updateStatus(@PathVariable Long id, @RequestParam String status){
        return repo.findById(id).map(a->{ a.setStatus(status); return ResponseEntity.ok(repo.save(a)); })
                .orElse(ResponseEntity.notFound().build());
    }
}
