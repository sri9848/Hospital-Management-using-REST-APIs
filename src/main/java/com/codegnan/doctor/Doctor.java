package com.codegnan.doctor;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer did;

	private String dname;
	private String specialist;
	private String email;
	private long phone;
	private int experience;     // years
	private String available;   // Yes / No

	public Doctor() {
		super();
	}

	public Doctor(Integer did, String dname, String specialist,
			String email, long phone, int experience, String available) {

		this.did = did;
		this.dname = dname;
		this.specialist = specialist;
		this.email = email;
		this.phone = phone;
		this.experience = experience;
		this.available = available;
	}

	// Getters & Setters

	public Integer getDid() {
		return did;
	}

	public void setDid(Integer did) {
		this.did = did;
	}

	public String getDname() {
		return dname;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public String getSpecialist() {
		return specialist;
	}

	public void setSpecialist(String specialist) {
		this.specialist = specialist;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}
}
