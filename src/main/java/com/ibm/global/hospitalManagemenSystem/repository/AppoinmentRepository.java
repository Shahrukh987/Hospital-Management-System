package com.ibm.global.hospitalManagemenSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibm.global.hospitalManagemenSystem.Entity.Appoinment;

@Repository
public interface AppoinmentRepository extends JpaRepository<Appoinment, Integer>{

}
