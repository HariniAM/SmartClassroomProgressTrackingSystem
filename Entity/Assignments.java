package com.example.SmartClassroom.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "assignments")
public class Assignments {

	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int assignid;
	
	
	@ManyToOne
	@JoinColumn(name = "taskgivento", referencedColumnName = "userid")
	private User taskgivento;
	
	
	@ManyToOne
	@JoinColumn(name = "taskgivenby", referencedColumnName = "userid")
	private User taskgivenby;
	
	
	@ManyToOne
	@JoinColumn(name = "taskgiven", referencedColumnName = "taskid")
	private Task taskgiven;
	
	
	private boolean studentcompleted = false;
	
	private boolean teacherApproved = false;
	
	private String status = "PENDING";

	public boolean isStudentcompleted() {
		return studentcompleted;
	}

	public void setStudentcompleted(boolean studentcompleted) {
		this.studentcompleted = studentcompleted;
	}

	public boolean isTeacherApproved() {
		return teacherApproved;
	}

	public void setTeacherApproved(boolean teacherApproved) {
		this.teacherApproved = teacherApproved;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getAssignid() {
		return assignid;
	}

	public void setAssignid(int assignid) {
		this.assignid = assignid;
	}


	public User getTaskgivento() {
		return taskgivento;
	}

	public void setTaskgivento(User taskgivento) {
		this.taskgivento = taskgivento;
	}

	public User getTaskgivenby() {
		return taskgivenby;
	}

	public void setTaskgivenby(User taskgivenby) {
		this.taskgivenby = taskgivenby;
	}

	public Task getTaskgiven() {
		return taskgiven;
	}

	public void setTaskgiven(Task taskgiven) {
		this.taskgiven = taskgiven;
	}


	
	
	
}
