package com.codegnan.patient.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codegnan.patient.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {

}
