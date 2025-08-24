package com.hms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
