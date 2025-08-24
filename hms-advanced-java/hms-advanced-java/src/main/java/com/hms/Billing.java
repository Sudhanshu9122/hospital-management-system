package com.hms;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "billing")
public class Billing {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long billId;

    @ManyToOne(optional = false)
    private Patient patient;

    private BigDecimal totalAmount;
    private String status; // PAID, UNPAID, PARTIAL
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getBillId() { return billId; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
