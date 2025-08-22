package com.ibm.global.hospitalManagemenSystem.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Appoinment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int Id;
	
	@ManyToOne
	@JoinColumn(name="patient_id")
	private Patient patient;
	
	@ManyToOne
	@JoinColumn(name="doctor_id")
	private DoctorEntity doctorEntity;
	
	private String appoinmentDate;

	public Appoinment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Appoinment(int id, Patient patient, DoctorEntity doctorEntity, String appoinmentDate) {
		super();
		Id = id;
		this.patient = patient;
		this.doctorEntity = doctorEntity;
		this.appoinmentDate = appoinmentDate;
	}

	@Override
	public String toString() {
		return "Appoinment [Id=" + Id + ", patient=" + patient + ", doctorEntity=" + doctorEntity + ", appoinmentDate="
				+ appoinmentDate + "]";
	}
	
	

}
