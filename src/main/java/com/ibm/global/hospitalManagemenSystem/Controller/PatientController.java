package com.ibm.global.hospitalManagemenSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.global.hospitalManagemenSystem.Entity.Patient;
import com.ibm.global.hospitalManagemenSystem.Service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	PatientService patientService;
@PostMapping("/add")
	public ResponseEntity<Patient> addPatient(@RequestBody Patient patient)
	{
		
		return ResponseEntity.ok(patientService.addPatient(patient));
	}
	@GetMapping("/getAll")
	public ResponseEntity<List<Patient>> getAllPatient()
	{
		return ResponseEntity.ok(patientService.getAllPatient());
	}
	@GetMapping("/{id}")
	public ResponseEntity<Patient>PatientById(@PathVariable("id") int id)
	{
		Patient patient = patientService.getPatientById(id);
		return ResponseEntity.ok(patient);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Patient> updstePatient(@PathVariable("id") int id,@RequestBody Patient patient)
	{
		return ResponseEntity.ok(patientService.updatePatient(id, patient));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deletePatient(@PathVariable("id")  int id)
	{
		patientService.deletePatient(id);
		return ResponseEntity.ok("Delete Success fully");
	}
}
