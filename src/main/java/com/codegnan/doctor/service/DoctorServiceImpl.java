package com.codegnan.doctor.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.doctor.Doctor;
import com.codegnan.doctor.repository.DoctorRepository;

@Service
public class DoctorServiceImpl implements DoctorService {

	private DoctorRepository doctorRepo;

	public DoctorServiceImpl(DoctorRepository doctorRepo) {
		this.doctorRepo = doctorRepo;
	}

	@Override
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepo.save(doctor);
	}

	@Override
	public Doctor getDoctor(Integer did) {
		return doctorRepo.findById(did)
				.orElseThrow(() -> 
				new RuntimeException("Doctor Not Found"));
	}

	@Override
	public List<Doctor> getAllDoctors() {
		return doctorRepo.findAll();
	}

	@Override
	public Doctor updateDoctor(Integer did, Doctor doctor) {

		Doctor db = getDoctor(did);

		db.setDname(doctor.getDname());
		db.setSpecialist(doctor.getSpecialist());
		db.setEmail(doctor.getEmail());
		db.setPhone(doctor.getPhone());
		db.setExperience(doctor.getExperience());
		db.setAvailable(doctor.getAvailable());

		return doctorRepo.save(db);
	}

	@Override
	public void deleteDoctor(Integer did) {
		doctorRepo.deleteById(did);
	}
}
