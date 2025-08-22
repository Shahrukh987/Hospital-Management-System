package com.ibm.global.hospitalManagemenSystem.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;



@Entity
public class Patient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pId;
	private String pName;
	private int age;
	private String disease;
	
	@OneToMany(mappedBy = "patient")
	private List<Appoinment> appoinmentsLists = new ArrayList<>();

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Patient(int pId, String pName, int age, String disease, List<Appoinment> appoinmentsLists) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.age = age;
		this.disease = disease;
		this.appoinmentsLists = appoinmentsLists;
	}

	public int getpId() {
		return pId;
	}

	public void setpId(int pId) {
		this.pId = pId;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public List<Appoinment> getAppoinmentsLists() {
		return appoinmentsLists;
	}

	public void setAppoinmentsLists(List<Appoinment> appoinmentsLists) {
		this.appoinmentsLists = appoinmentsLists;
	}

	@Override
	public String toString() {
		return "Patient [pId=" + pId + ", pName=" + pName + ", age=" + age + ", disease=" + disease
				+ ", appoinmentsLists=" + appoinmentsLists + "]";
	}
	
	
	
	
	

}
