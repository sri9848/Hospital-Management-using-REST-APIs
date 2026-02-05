package com.codegnan.patient;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pid;

	private String pname;
	private String disease;
	private Integer age;
	private String gender;
	private Long phone;
	private String address;
	private String admitted; // Yes / No

	public Patient() {
		super();
	}

	public Patient(Integer pid, String pname, String disease,
			Integer age, String gender, Long phone,
			String address, String admitted) {

		this.pid = pid;
		this.pname = pname;
		this.disease = disease;
		this.age = age;
		this.gender = gender;
		this.phone = phone;
		this.address = address;
		this.admitted = admitted;
	}

	// Getters and Setters

	public Integer getPid() {
		return pid;
	}

	public void setPid(Integer pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Long getPhone() {
		return phone;
	}

	public void setPhone(Long phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAdmitted() {
		return admitted;
	}

	public void setAdmitted(String admitted) {
		this.admitted = admitted;
	}
}
