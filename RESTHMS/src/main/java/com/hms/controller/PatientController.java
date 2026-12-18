package com.hms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hms.entity.Patient;
import com.hms.service.PatientService;

@RestController
public class PatientController {

	private PatientService service;
	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<?> savePatient(@RequestBody Patient patient){
		Patient obj = service.savePatient(patient);
		if(obj != null) {
			return new ResponseEntity<>("saved patient succesfully..",HttpStatus.ACCEPTED); 
		}else {
			return new ResponseEntity<>("Error in registering patient..",HttpStatus.INTERNAL_SERVER_ERROR); 
		}
	}
	
	@GetMapping
	public ResponseEntity<?> fetchAllPatients(){
		List<Patient> patientsList = service.fetchAllPatients();
		if(patientsList.isEmpty()) {
			return new ResponseEntity<>("No data exists in patients table...", HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>(patientsList,HttpStatus.FOUND);
		}
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> findPatient(@PathVariable Integer id){
		Patient obj = service.findPatient(id);
		if(obj.getId() != null) {
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Invalid patient id/patient not found in db..",HttpStatus.NOT_FOUND);	
		}
	}
	
	@PutMapping
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient){
		Patient p = service.findPatient(patient.getId());
		if(p.getId() != null) {
			service.savePatient(patient);
			return new ResponseEntity<>("updated patient record succesfully..",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Invalid patient ID..",HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deletePatient(@PathVariable Integer id){
		Patient obj = service.findPatient(id);
		if(obj.getId() != null) {
			service.deletePatient(id);
			return new ResponseEntity<>("Patient deleted successfully.. ", HttpStatus.FOUND);
		}else{
			return new ResponseEntity<>("Error in deleting patient record.. provided invalid ID ..", HttpStatus.BAD_REQUEST);
		}
	}

	
}
