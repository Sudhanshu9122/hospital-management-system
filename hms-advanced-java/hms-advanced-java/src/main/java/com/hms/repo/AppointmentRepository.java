package com.hms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}
