package com.codegnan.doctor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.codegnan.doctor.Doctor;
import com.codegnan.doctor.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

	private DoctorService doctorService;

	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Doctor create(@RequestBody Doctor doctor) {
		return doctorService.addDoctor(doctor);
	}

	@GetMapping("/{id}")
	public Doctor get(@PathVariable Integer id) {
		return doctorService.getDoctor(id);
	}

	@GetMapping
	public List<Doctor> getAll() {
		return doctorService.getAllDoctors();
	}

	@PutMapping("/{id}")
	public Doctor update(@PathVariable Integer id,
			@RequestBody Doctor doctor) {

		return doctorService.updateDoctor(id, doctor);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer id) {
		doctorService.deleteDoctor(id);
	}
}
