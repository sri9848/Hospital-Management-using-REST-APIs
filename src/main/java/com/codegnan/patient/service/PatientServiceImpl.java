package com.codegnan.patient.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.patient.Patient;
import com.codegnan.patient.repository.PatientRepository;
import com.codegnan.patient.service.PatientService;

@Service
public class PatientServiceImpl implements PatientService {

	private final PatientRepository repo;

	public PatientServiceImpl(PatientRepository repo) {
		this.repo = repo;
	}

	@Override
	public Patient addPatient(Patient patient) {
		return repo.save(patient);
	}

	@Override
	public Patient getPatientById(Integer pid) {
		return repo.findById(pid)
				.orElseThrow(() ->
					new RuntimeException("Patient Not Found"));
	}

	@Override
	public List<Patient> getAllPatients() {
		return repo.findAll();
	}

	@Override
	public Patient updatePatient(Integer pid, Patient patient) {

		Patient db = getPatientById(pid);

		db.setPname(patient.getPname());
		db.setDisease(patient.getDisease());
		db.setAge(patient.getAge());
		db.setGender(patient.getGender());
		db.setPhone(patient.getPhone());
		db.setAddress(patient.getAddress());
		db.setAdmitted(patient.getAdmitted());

		return repo.save(db);
	}

	@Override
	public void deletePatient(Integer pid) {
		repo.deleteById(pid);
	}
}
