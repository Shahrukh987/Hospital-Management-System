package com.ibm.global.hospitalManagemenSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibm.global.hospitalManagemenSystem.Entity.Patient;
import com.ibm.global.hospitalManagemenSystem.excepton.ResourceNotFoundException;
import com.ibm.global.hospitalManagemenSystem.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
    PatientRepository patientRepository;
	
    //  save patient
	public Patient addPatient(Patient patient)
	{
		return patientRepository.save(patient);
		
	}
	
	public List<Patient> getAllPatient()
	{
		return patientRepository.findAll();
	}
	
	public Patient getPatientById(int id)
	{
		return patientRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("patient mot fount with"+id));
		  
	}
	
	public Patient updatePatient(int id,Patient upDatePaitent)
	{
		Patient patient =getPatientById(id);
		patient.setpName(upDatePaitent.getpName());
		patient.setAge(upDatePaitent.getAge());
		patient.setDisease(upDatePaitent.getDisease());
		return patientRepository.save(patient) ;
	}
	
	public void deletePatient(int id)
	{
		Patient patient =getPatientById(id);
		patientRepository.delete(patient);
	}
	
	

}
