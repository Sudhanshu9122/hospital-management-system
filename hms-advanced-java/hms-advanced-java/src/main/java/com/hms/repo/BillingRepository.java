package com.hms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.Billing;

public interface BillingRepository extends JpaRepository<Billing, Long> {}
