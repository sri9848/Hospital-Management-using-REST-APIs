package com.codegnan.patient.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.codegnan.patient.Patient;
import com.codegnan.patient.repository.PatientRepository;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

	private final PatientRepository repo;

	public PatientController(PatientRepository repo) {
		this.repo = repo;
	}

	// Add Patient
	@PostMapping
	public Patient save(@RequestBody Patient patient) {
		return repo.save(patient);
	}

	// Get All Patients
	@GetMapping
	public List<Patient> getAll() {
		return repo.findAll();
	}

	// Get Patient By ID
	@GetMapping("/{id}")
	public Patient getById(@PathVariable Integer id) {
		return repo.findById(id).orElseThrow();
	}

	// Update Patient
	@PutMapping("/{id}")
	public Patient update(@PathVariable Integer id,
			@RequestBody Patient patient) {

		Patient db = repo.findById(id).orElseThrow();

		db.setPname(patient.getPname());
		db.setDisease(patient.getDisease());
		db.setAge(patient.getAge());
		db.setGender(patient.getGender());
		db.setPhone(patient.getPhone());
		db.setAddress(patient.getAddress());
		db.setAdmitted(patient.getAdmitted());

		return repo.save(db);
	}

	// Delete Patient
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Integer id) {
		repo.deleteById(id);
	}
}
