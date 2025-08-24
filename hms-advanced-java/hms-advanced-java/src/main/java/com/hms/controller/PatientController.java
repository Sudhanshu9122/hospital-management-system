package com.hms.controller;

import com.hms.Patient;
import com.hms.repo.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientRepository repo;
    public PatientController(PatientRepository repo){ this.repo = repo; }

    @PostMapping
    public ResponseEntity<Patient> create(@Valid @RequestBody Patient p){
        return ResponseEntity.ok(repo.save(p));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Patient> all(){ return repo.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id, @RequestBody Patient p){
        return repo.findById(id).map(existing -> {
            existing.setName(p.getName());
            existing.setAge(p.getAge());
            existing.setGender(p.getGender());
            existing.setPhone(p.getPhone());
            existing.setAddress(p.getAddress());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(repo.existsById(id)){ repo.deleteById(id); return ResponseEntity.noContent().build(); }
        return ResponseEntity.notFound().build();
    }
}
