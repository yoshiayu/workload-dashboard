package com.example.workload_dashboard.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.workload_dashboard.entity.Consultant;
import com.example.workload_dashboard.entity.WorkRecord;
import com.example.workload_dashboard.repository.ConsultantRepository;
import com.example.workload_dashboard.repository.WorkRecordRepository;

@Controller
@RequestMapping("/workrecords")
public class WorkRecordController {

	private final WorkRecordRepository workRecordRepository;
	private final ConsultantRepository consultantRepository;

	public WorkRecordController(WorkRecordRepository workRecordRepository,
			ConsultantRepository consultantRepository) {
		this.workRecordRepository = workRecordRepository;
		this.consultantRepository = consultantRepository;
	}

	@GetMapping
	public String list(Model model) {
		List<WorkRecord> records = workRecordRepository.findAll();
		model.addAttribute("records", records);
		model.addAttribute("pageTitle", "工数一覧");
		return "workrecord_list";
	}

	@GetMapping("/new")
	public String showNewForm(Model model) {
		WorkRecord record = new WorkRecord();
		record.setWorkDate(LocalDate.now());
		record.setHours(BigDecimal.valueOf(1.0));

		model.addAttribute("record", record);
		model.addAttribute("consultants", consultantRepository.findAll());
		model.addAttribute("pageTitle", "工数登録");
		return "workrecord_form";
	}

	@PostMapping
	public String create(@RequestParam Long consultantId,
			@ModelAttribute WorkRecord record) {
		Consultant consultant = consultantRepository.findById(consultantId)
				.orElseThrow(() -> new IllegalArgumentException("Invalid consultant id: " + consultantId));
		record.setConsultant(consultant);
		workRecordRepository.save(record);
		return "redirect:/workrecords";
	}
}