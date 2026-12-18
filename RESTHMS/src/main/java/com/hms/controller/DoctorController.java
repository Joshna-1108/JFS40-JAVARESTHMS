package com.hms.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hms.entity.Doctor;
import com.hms.service.DoctorService;

@RestController
@RequestMapping("/hms/api")
public class DoctorController {
	
	private DoctorService service;
	public DoctorController(DoctorService service) {
		super();
		this.service = service;
	}
	
	
	@PostMapping
	public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor){
		Doctor obj = service.saveDoctor(doctor);
		if(obj != null){
			return new ResponseEntity<>("saved doctor succesfully...",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("error in saving doctor...",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping
	public ResponseEntity<?> fetchAllData(){
		List<Doctor> docList = service.fetchAllData();
		if(docList.isEmpty()) {
			return new ResponseEntity<>("No data found...",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>(docList,HttpStatus.FOUND);
		}
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> searchDoctor(@PathVariable Integer id ){
		Doctor obj = service.searchDoctor(id);
		if(obj.getId() != null){
			return new ResponseEntity<>(obj,HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Invalid doctor id...",HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping
	public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor){
		Doctor obj = service.searchDoctor(doctor.getId());
		if(obj.getId() != null){
			service.saveDoctor(doctor);
			return new ResponseEntity<>("Doctor updated succesfully..",HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Invalid doctor id...",HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteDoctor(@PathVariable Integer id ){
		Doctor obj = service.searchDoctor(id);
		if(obj.getId() != null){
			service.deleteDoctor(id);
			return new ResponseEntity<>("Doctor deleted succesfully...",HttpStatus.FOUND);
		}else {
			return new ResponseEntity<>("Invalid doctor id...",HttpStatus.NOT_FOUND);
		}
	}
	
	
}
