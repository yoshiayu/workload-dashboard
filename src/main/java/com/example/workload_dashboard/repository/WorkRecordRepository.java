package com.example.workload_dashboard.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.workload_dashboard.entity.WorkRecord;

public interface WorkRecordRepository extends JpaRepository<WorkRecord, Long> {

	List<WorkRecord> findByWorkDateBetween(LocalDate from, LocalDate to);

	List<WorkRecord> findByConsultantIdAndWorkDateBetween(Long consultantId,
			LocalDate from,
			LocalDate to);
}