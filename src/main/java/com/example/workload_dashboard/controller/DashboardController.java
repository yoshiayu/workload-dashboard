package com.example.workload_dashboard.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.workload_dashboard.entity.Consultant;
import com.example.workload_dashboard.entity.WorkRecord;
import com.example.workload_dashboard.repository.ConsultantRepository;
import com.example.workload_dashboard.repository.WorkRecordRepository;

@Controller
public class DashboardController {

	private final WorkRecordRepository workRecordRepository;
	private final ConsultantRepository consultantRepository;

	public DashboardController(WorkRecordRepository workRecordRepository,
			ConsultantRepository consultantRepository) {
		this.workRecordRepository = workRecordRepository;
		this.consultantRepository = consultantRepository;
	}

	@GetMapping("/dashboard")
	public String dashboard(@RequestParam(name = "month", required = false) String month,
			@RequestParam(name = "consultantId", required = false) Long consultantId,
			Model model) {

		YearMonth targetMonth;
		if (month != null && !month.isBlank()) {
			targetMonth = YearMonth.parse(month); // "2025-11" 形式を想定
		} else {
			targetMonth = YearMonth.now();
		}

		LocalDate from = targetMonth.atDay(1);
		LocalDate to = targetMonth.atEndOfMonth();

		List<WorkRecord> records;
		if (consultantId != null) {
			records = workRecordRepository.findByConsultantIdAndWorkDateBetween(
					consultantId, from, to);
		} else {
			records = workRecordRepository.findByWorkDateBetween(from, to);
		}

		// プロジェクト別に工数集計
		Map<String, BigDecimal> hoursByProject = new LinkedHashMap<>();
		for (WorkRecord record : records) {
			String project = record.getProjectName();
			BigDecimal hours = record.getHours();
			hoursByProject.merge(project, hours, BigDecimal::add);
		}

		List<String> projectLabels = new ArrayList<>(hoursByProject.keySet());
		List<BigDecimal> projectHours = new ArrayList<>(hoursByProject.values());

		List<Consultant> consultants = consultantRepository.findAll();

		model.addAttribute("consultants", consultants);
		model.addAttribute("selectedMonth", targetMonth.toString()); // "2025-11"
		model.addAttribute("selectedConsultantId", consultantId);
		model.addAttribute("projectLabels", projectLabels);
		model.addAttribute("projectHours", projectHours);

		model.addAttribute("from", from);
		model.addAttribute("to", to);
		model.addAttribute("totalRecords", records.size());
		model.addAttribute("pageTitle", "工数ダッシュボード");

		return "dashboard";
	}
}