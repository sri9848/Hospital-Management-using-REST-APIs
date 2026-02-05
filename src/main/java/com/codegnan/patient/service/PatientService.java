package com.codegnan.patient.service;

import java.util.List;

import com.codegnan.patient.Patient;

public interface PatientService {

	Patient addPatient(Patient patient);

	Patient getPatientById(Integer pid);

	List<Patient> getAllPatients();

	Patient updatePatient(Integer pid, Patient patient);

	void deletePatient(Integer pid);
}
