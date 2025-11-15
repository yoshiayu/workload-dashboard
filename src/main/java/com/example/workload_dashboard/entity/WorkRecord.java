package com.example.workload_dashboard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "work_records")
public class WorkRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "consultant_id")
	private Consultant consultant;

	@Column(name = "work_date", nullable = false)
	private LocalDate workDate;

	@Column(name = "project_name", nullable = false, length = 200)
	private String projectName;

	@Column(nullable = false, precision = 5, scale = 2)
	private BigDecimal hours;

	@Column(nullable = false)
	private boolean billable;

	public WorkRecord() {
	}

	public Long getId() {
		return id;
	}

	public Consultant getConsultant() {
		return consultant;
	}

	public LocalDate getWorkDate() {
		return workDate;
	}

	public String getProjectName() {
		return projectName;
	}

	public BigDecimal getHours() {
		return hours;
	}

	public boolean isBillable() {
		return billable;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setConsultant(Consultant consultant) {
		this.consultant = consultant;
	}

	public void setWorkDate(LocalDate workDate) {
		this.workDate = workDate;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public void setHours(BigDecimal hours) {
		this.hours = hours;
	}

	public void setBillable(boolean billable) {
		this.billable = billable;
	}
}