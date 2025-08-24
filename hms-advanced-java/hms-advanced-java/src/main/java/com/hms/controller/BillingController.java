package com.hms.controller;

import com.hms.Billing;
import com.hms.Patient;
import com.hms.repo.BillingRepository;
import com.hms.repo.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final BillingRepository repo;
    private final PatientRepository patientRepo;

    public BillingController(BillingRepository repo, PatientRepository patientRepo){
        this.repo = repo; this.patientRepo = patientRepo;
    }

    @PostMapping
    public ResponseEntity<Billing> create(@RequestParam Long patientId,
                                          @RequestParam BigDecimal totalAmount){
        Patient p = patientRepo.findById(patientId).orElse(null);
        if(p==null) return ResponseEntity.badRequest().build();
        Billing b = new Billing();
        b.setPatient(p);
        b.setTotalAmount(totalAmount);
        b.setStatus("UNPAID");
        return ResponseEntity.ok(repo.save(b));
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<Billing> pay(@PathVariable Long id){
        return repo.findById(id).map(b->{ b.setStatus("PAID"); return ResponseEntity.ok(repo.save(b)); })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Billing> all(){ return repo.findAll(); }
}
