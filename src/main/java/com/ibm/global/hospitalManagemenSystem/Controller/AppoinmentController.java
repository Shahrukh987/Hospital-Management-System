package com.ibm.global.hospitalManagemenSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.global.hospitalManagemenSystem.Entity.Appoinment;
import com.ibm.global.hospitalManagemenSystem.Service.AppoinmentService;

@RestController
@RequestMapping("/appoinment")
public class AppoinmentController {
	
	@Autowired
	AppoinmentService appoinmentService;
	
	@PostMapping("/createappoinment")
	public ResponseEntity<Appoinment> createAppoinment(@RequestBody Appoinment appoinment)
	{
		return ResponseEntity.ok(appoinmentService.createAppoinment(appoinment));
	}
	
	@GetMapping("/allappoinment")
	public ResponseEntity<List<Appoinment>> getAllAppoinment()
	{
		return ResponseEntity.ok(appoinmentService.gellAllAppoinment());
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<Appoinment> getAll(@PathVariable ("id") int id)
	{
		return ResponseEntity.ok(appoinmentService.getAppoinment(id));
	}

}
