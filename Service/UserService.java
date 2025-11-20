package com.example.SmartClassroom.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.SmartClassroom.Entity.User;
import com.example.SmartClassroom.Repository.AssignmentRepository;
import com.example.SmartClassroom.Repository.TaskRepository;
import com.example.SmartClassroom.Repository.UserRepository;
import com.example.SmartClassroom.DTO.UserDTO;

@Service
public class UserService {

	@Autowired
	private UserRepository urepo;
	
	@Autowired
	private TaskRepository trepo;
	  
	@Autowired
	private AssignmentRepository arepo;
	

//	add user with validation
	public ResponseEntity<?> addUser(UserDTO user) {
		if(user.getUsername()==null || user.getUserrole()==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("All feilds are mandotory");
		}
		
		if(urepo.existsByUsername(user.getUsername())){
			return ResponseEntity.status(HttpStatus.CONFLICT).body("User aldready exists");
		}
		
		
		User u = new User();
		u.setUsername(user.getUsername());
		u.setUserrole(user.getUserrole());
		
		User savedUser = urepo.save(u);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser + "User created successfully");
		
	}	
	
	public List<User> listOfStudents(){
		return urepo.findByUserrole("STUDENT");
	}
	
	public List<User> listOfTeachers(){
		return urepo.findByUserrole("TEACHER");
	}
	
}
