package com.hms.controller;

import com.hms.*;
import com.hms.repo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class MedicalRecordController {

    private final MedicalRecordRepository repo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;

    public MedicalRecordController(MedicalRecordRepository repo, PatientRepository patientRepo, DoctorRepository doctorRepo){
        this.repo = repo; this.patientRepo = patientRepo; this.doctorRepo = doctorRepo;
    }

    @PostMapping
    public ResponseEntity<MedicalRecord> create(@RequestParam Long patientId,
                                                @RequestParam Long doctorId,
                                                @RequestParam String diagnosis,
                                                @RequestParam String prescription){
        Patient p = patientRepo.findById(patientId).orElse(null);
        Doctor d = doctorRepo.findById(doctorId).orElse(null);
        if(p==null || d==null) return ResponseEntity.badRequest().build();
        MedicalRecord mr = new MedicalRecord();
        mr.setPatient(p);
        mr.setDoctor(d);
        mr.setDiagnosis(diagnosis);
        mr.setPrescription(prescription);
        return ResponseEntity.ok(repo.save(mr));
    }

    @GetMapping
    public List<MedicalRecord> all(){ return repo.findAll(); }
}
