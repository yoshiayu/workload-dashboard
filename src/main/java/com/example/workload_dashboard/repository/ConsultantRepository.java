package com.example.workload_dashboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.workload_dashboard.entity.Consultant;

public interface ConsultantRepository extends JpaRepository<Consultant, Long> {
}