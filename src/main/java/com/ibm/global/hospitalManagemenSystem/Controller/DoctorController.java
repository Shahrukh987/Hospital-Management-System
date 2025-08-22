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

import com.ibm.global.hospitalManagemenSystem.Entity.DoctorEntity;
import com.ibm.global.hospitalManagemenSystem.Service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	@Autowired
	DoctorService doctorService;

	@PostMapping("/add")
	public ResponseEntity<DoctorEntity> Add(@RequestBody DoctorEntity doctorEntity)
	{
		return ResponseEntity.ok(doctorService.add(doctorEntity));
		
	}
	@GetMapping("/getAll")
	public ResponseEntity<List<DoctorEntity>> getAll()
	{
		List<DoctorEntity> getAll = doctorService.GetAll();
		
		return ResponseEntity.ok(getAll);
	}
	@GetMapping("/{dId}")
	public  ResponseEntity<DoctorEntity> getById(@PathVariable("dId") int dId)
	{
		return ResponseEntity.ok(doctorService.getById(dId));
	}
	
	@PutMapping("/update/{dId}")
	public ResponseEntity<DoctorEntity>update(@PathVariable ("dId") int dId, @RequestBody DoctorEntity doctorEntity)
	{
		return ResponseEntity.ok(doctorService.update(dId, doctorEntity));
	}
	
	@DeleteMapping("/delete/{dId}")
	public ResponseEntity<String> delete(@PathVariable("dId") int dId)
	{
		doctorService.DeleteDoctor(dId);
		return ResponseEntity.ok("Delete Success Full");
	}
}
