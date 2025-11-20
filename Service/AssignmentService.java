package com.example.SmartClassroom.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.SmartClassroom.Entity.Assignments;
import com.example.SmartClassroom.Entity.Task;
import com.example.SmartClassroom.Entity.User;
import com.example.SmartClassroom.Repository.AssignmentRepository;
import com.example.SmartClassroom.Repository.TaskRepository;
import com.example.SmartClassroom.Repository.UserRepository;

@Service
public class AssignmentService {

	
	@Autowired
	private UserRepository urepo;
	
	@Autowired 
	private TaskRepository trepo;
	
	@Autowired
	private AssignmentRepository arepo;
	
	public ResponseEntity<?> assignTask(String taskgivenby, String taskgivento, String taskgiven){
		
		
		Optional<User> student = Optional.ofNullable(urepo.findByUsername(taskgivento));
		if(student.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found!");
		}
		
		User s = student.get();
		
		Optional<User> teacher = Optional.ofNullable(urepo.findByUsername(taskgivenby));
		if(teacher.isEmpty()) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Teacher does not exists!");
		}
		
		User t = teacher.get();
		
		if(t.getUsername().trim().equalsIgnoreCase(s.getUsername().trim())){
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Teacher and student cannot be the same!");
		}
		
		Optional<Task> given = Optional.ofNullable(trepo.findByTaskname(taskgiven));
		if(given.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found!");
		}
		
		Task task = given.get();
		
		
		if(!"teacher".equalsIgnoreCase(t.getUserrole())) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Only teachers can assign tasks!");
		}
		
		if(!"student".equalsIgnoreCase(s.getUserrole())) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).
					
					body("Task can only be assigned to student");
		}
		
	
		boolean aldreadyAssigned = arepo.existsByTaskgivenAndTaskgivenbyAndTaskgivento(task,t,s);
		if(aldreadyAssigned) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("This task is aldready to the same student by same teacher!");
		}
		Assignments a = new Assignments();
		
		a.setTaskgivenby(t);
		a.setTaskgivento(s);
		a.setTaskgiven(task);
		
		Assignments savedAssignment = arepo.save(a);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedAssignment + "Task assigned successfully!");
		
	}
	

	public ResponseEntity<?> studentMarkCompleted(User taskgivento, User taskgiven){
		
		Assignments assignment = arepo.findByTaskgiventoAndTaskgivenby(taskgivento, taskgiven);
		
		if(assignment==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Assignmenet is not found for this student and task!");
		}
		
		if(assignment.isStudentcompleted()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("You aldready submitted this assignment!");
		}
		
		assignment.setStudentcompleted(true);
		assignment.setStatus("SUBMITTED");
		arepo.save(assignment);
		
		return ResponseEntity.ok("Assignment submitted. Waiting for teacher approval!");
		
	}
	
	
	public ResponseEntity<?> teacherApprove(User taskgivento, User taskgiven){
		
		Assignments assignment = arepo.findByTaskgiventoAndTaskgivenby(taskgivento, taskgiven);
		
		if(assignment == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Assignmenet is not found for this student and task!");
		}
		
		if(!assignment.isStudentcompleted()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The student has not submitted the assignment yet!");
		}
		
		if(assignment.isTeacherApproved()) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("This assignment has aldready been approved!");
		}
		
		assignment.setTeacherApproved(true);
		assignment.setStatus("COMPLETED");
		arepo.save(assignment);
		
		return ResponseEntity.ok("Assignment approved successfully");
	}
		

}

