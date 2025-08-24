package com.hms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {}
