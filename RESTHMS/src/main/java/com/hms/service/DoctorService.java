package com.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.entity.Doctor;
import com.hms.repository.DoctorRepository;

@Service
public class DoctorService {
	
	private DoctorRepository repository;
	public DoctorService(DoctorRepository repository) {
		super();
		this.repository = repository;
	}
	
	public Doctor saveDoctor(Doctor doctor) {
		return repository.save(doctor);
	}
	public List<Doctor> fetchAllData() {
		return repository.findAll();
	}
	public Doctor searchDoctor(Integer id) {
		return repository.findById(id).orElse(new Doctor());
	}
	public void deleteDoctor(Integer id) {
		repository.deleteById(id);
	}
	
	
}
