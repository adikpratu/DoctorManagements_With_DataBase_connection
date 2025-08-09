package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
@Service
public interface DoctorService {
	
	public void save(Doctor d);
	public void delete(int id);
	public Doctor getDoctor(int id);
	void deleteAll();
	
	

}
