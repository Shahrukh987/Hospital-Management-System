package com.ibm.global.hospitalManagemenSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibm.global.hospitalManagemenSystem.Entity.DoctorEntity;
import com.ibm.global.hospitalManagemenSystem.excepton.ResourceNotFoundException;
import com.ibm.global.hospitalManagemenSystem.repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DoctorRepository doctorRepository;
	
	public DoctorEntity add(DoctorEntity doctorEntity)
	{
		return doctorRepository.save(doctorEntity);
	}
	
	public List<DoctorEntity> GetAll()
	{
		return doctorRepository.findAll();
	}
	
	public DoctorEntity getById(int dId)
	{
		return doctorRepository.findById(dId).orElseThrow(()-> new ResourceNotFoundException("Doctor is not match with ID "+dId));
	}
	
	public DoctorEntity update(int dId,DoctorEntity updateDoctorEntity)
	{
		DoctorEntity doctorEntity = getById(dId);
		doctorEntity.setdName(updateDoctorEntity.getdName());
		doctorEntity.setSpecialization(updateDoctorEntity.getSpecialization());
		doctorEntity.setContact(updateDoctorEntity.getContact());
		
		return doctorRepository.save(doctorEntity);
	}
	
	public void DeleteDoctor(int dId)
	{
		DoctorEntity doctorEntity = getById(dId);
		doctorRepository.delete(doctorEntity);
	}
	
	
}
