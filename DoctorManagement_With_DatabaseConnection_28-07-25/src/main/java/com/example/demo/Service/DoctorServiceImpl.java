package com.example.demo.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.DoctorRepo;
import com.example.demo.entity.Doctor;
@Service
public class DoctorServiceImpl implements DoctorService {
	@Autowired
DoctorRepo Repo;
	@Override
	public void save(Doctor d) {
	
		Repo.save(d);
	}

	@Override
	public void delete(int id) {
		Repo.deleteById(id);
	
	}

	@Override
	public Doctor getDoctor(int id) {
		Repo.findAll();
		return (null);
	}

	@Override
	public void deleteAll() {
		Repo.deleteAll();
		
		
	}
	

}
