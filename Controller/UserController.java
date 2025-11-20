package com.example.SmartClassroom.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SmartClassroom.DTO.TaskDTO;
import com.example.SmartClassroom.DTO.UserDTO;
import com.example.SmartClassroom.Entity.Task;
import com.example.SmartClassroom.Entity.User;
import com.example.SmartClassroom.Repository.TaskRepository;
import com.example.SmartClassroom.Service.AssignmentService;
import com.example.SmartClassroom.Service.TaskService;
import com.example.SmartClassroom.Service.UserService;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService uservice;
	
	@Autowired
	private TaskService tservice;
	
	@Autowired
	private AssignmentService aservice;

	
	@PostMapping("/AddUser")
	public ResponseEntity<?> addUser(@RequestBody UserDTO user) {
		
		return uservice.addUser(user);
	}
	
	@PostMapping("/AddTask/{username}")
	public ResponseEntity<?> addTask(@PathVariable String username, @RequestBody Task task){
		return tservice.addTask(username, task);
	}
	
	@PostMapping("/AssignTask/{taskgivenby}/{taskgivento}/{taskgiven}")
	public ResponseEntity<?> assignTask(@PathVariable String taskgivenby, @PathVariable String taskgivento, @PathVariable String  taskgiven){
		return aservice.assignTask(taskgivenby, taskgivento, taskgiven);
	}
	
	@GetMapping("/ViewTasks")
	public ResponseEntity<List<TaskDTO>> listTasks(){
		return ResponseEntity.ok(tservice.listTasks());
	}
	
	@PostMapping("/student-completion/{taskgivento}/{taskgivenby}")
	public ResponseEntity<?> studentMarkCompleted(@PathVariable User taskgivento, @PathVariable User taskgiven){
		return aservice.studentMarkCompleted(taskgivento, taskgiven);
	}
	
	@PostMapping("teacher-approval/{taskgivento}/{taskgiven}")
	public ResponseEntity<?> teacherApprove(User taskgivento, User taskgiven){
		return aservice.teacherApprove(taskgivento, taskgiven);
	}
	
	@GetMapping("/viewstudents")
	public ResponseEntity<List<User>> listOfStudents(){
		return ResponseEntity.ok(uservice.listOfStudents());
	}
	
	@GetMapping("/viewteachers")
	public ResponseEntity<List<User>> listOfTeachers(){
		return ResponseEntity.ok(uservice.listOfTeachers());
	}
}
