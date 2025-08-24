package com.hms.controller;

import com.hms.Doctor;
import com.hms.repo.DoctorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository repo;
    public DoctorController(DoctorRepository repo){ this.repo = repo; }

    @PostMapping
    public ResponseEntity<Doctor> create(@RequestBody Doctor d){ return ResponseEntity.ok(repo.save(d)); }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Doctor> all(){ return repo.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> update(@PathVariable Long id, @RequestBody Doctor d){
        return repo.findById(id).map(existing -> {
            existing.setName(d.getName());
            existing.setSpecialization(d.getSpecialization());
            existing.setPhone(d.getPhone());
            existing.setSchedule(d.getSchedule());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(repo.existsById(id)){ repo.deleteById(id); return ResponseEntity.noContent().build(); }
        return ResponseEntity.notFound().build();
    }
}
