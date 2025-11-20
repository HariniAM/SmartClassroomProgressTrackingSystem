package com.example.SmartClassroom.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.SmartClassroom.DTO.TaskDTO;
import com.example.SmartClassroom.Entity.Task;
import com.example.SmartClassroom.Entity.User;
import com.example.SmartClassroom.Repository.TaskRepository;
import com.example.SmartClassroom.Repository.UserRepository;

@Service
public class TaskService {
	
	@Autowired
	private UserRepository urepo;
	
	@Autowired
	private TaskRepository trepo;
	
	public ResponseEntity<?> addTask(String username, Task task){
		if(!urepo.existsByUsername(username)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
		}
		
		User u = urepo.findByUsername(username);
		
		if(!"teacher".equalsIgnoreCase(u.getUserrole())) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Only teachers can add tasks");
		}
		
		task.setPostedby(u);
		Task savedTask = trepo.save(task);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Task added successfully");
	}
	
	public List<TaskDTO> listTasks(){
		return trepo.listTasks();
	}
}
