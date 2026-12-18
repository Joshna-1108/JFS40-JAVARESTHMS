package com.hms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hms.entity.Patient;
import com.hms.repository.PatientRepository;

@Service
public class PatientService {

	private PatientRepository repository;
	public PatientService(PatientRepository repository) {
		super();
		this.repository = repository;
	}
	public Patient savePatient(Patient patient) {
		return repository.save(patient);
	}
	public List<Patient> fetchAllPatients() {
		return repository.findAll();
	}
	public Patient findPatient(Integer id) {
		return repository.findById(id).orElse(new Patient());
	}
	public void deletePatient(Integer id) {
		repository.deleteById(id);
	}
	
}
