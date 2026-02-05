package com.codegnan.doctor.service;

import java.util.List;

import com.codegnan.doctor.Doctor;

public interface DoctorService {

	Doctor addDoctor(Doctor doctor);

	Doctor getDoctor(Integer did);

	List<Doctor> getAllDoctors();

	Doctor updateDoctor(Integer did, Doctor doctor);

	void deleteDoctor(Integer did);
}
