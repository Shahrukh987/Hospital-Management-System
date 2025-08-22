package com.ibm.global.hospitalManagemenSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibm.global.hospitalManagemenSystem.Entity.Appoinment;
import com.ibm.global.hospitalManagemenSystem.excepton.ResourceNotFoundException;
import com.ibm.global.hospitalManagemenSystem.repository.AppoinmentRepository;

@Service
public class AppoinmentService {
	
	@Autowired
	AppoinmentRepository appoinmentRepository;
	
	public Appoinment createAppoinment(Appoinment appoinment)
	{
		
		return appoinmentRepository.save(appoinment);
	}
	
	public List<Appoinment> gellAllAppoinment()
	{
		return appoinmentRepository.findAll();
	}
	
	public Appoinment getAppoinment(int id)
	{
		return appoinmentRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Appoinment not book with ID"+id));
	}

}
