package com.ibm.global.hospitalManagemenSystem.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class DoctorEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int dId;
private String dName;
private String specialization;
private String contact;

@OneToMany(mappedBy = "doctorEntity")
private List<Appoinment> appoinmentsList = new ArrayList<>();

public DoctorEntity() {
	super();
	// TODO Auto-generated constructor stub
}

public DoctorEntity(int dId, String dName, String specialization, String contact, List<Appoinment> appoinmentsList) {
	super();
	this.dId = dId;
	this.dName = dName;
	this.specialization = specialization;
	this.contact = contact;
	this.appoinmentsList = appoinmentsList;
}

public int getdId() {
	return dId;
}

public void setdId(int dId) {
	this.dId = dId;
}

public String getdName() {
	return dName;
}

public void setdName(String dName) {
	this.dName = dName;
}

public String getSpecialization() {
	return specialization;
}

public void setSpecialization(String specialization) {
	this.specialization = specialization;
}

public String getContact() {
	return contact;
}

public void setContact(String contact) {
	this.contact = contact;
}

public List<Appoinment> getAppoinmentsList() {
	return appoinmentsList;
}

public void setAppoinmentsList(List<Appoinment> appoinmentsList) {
	this.appoinmentsList = appoinmentsList;
}

@Override
public String toString() {
	return "DoctorEntity [dId=" + dId + ", dName=" + dName + ", specialization=" + specialization + ", contact="
			+ contact + ", appoinmentsList=" + appoinmentsList + "]";
}



}
