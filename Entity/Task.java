package com.example.SmartClassroom.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="task")
public class Task {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int taskid;
	 
	@Column(nullable = false)
	private String taskname;
	
	
	private String tasksdetails;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn (name = "postedby", referencedColumnName = "userid")
	private User postedby;


	public int getTaskid() {
		return taskid;
	}


	public void setTaskid(int taskid) {
		this.taskid = taskid;
	}
	

	public String getTaskname() {
		return taskname;
	}


	public void setTaskname(String taskname) {
		this.taskname = taskname;
	}


	public String getTasksdetails() {
		return tasksdetails;
	}


	public void setTasksdetails(String tasksdetails) {
		this.tasksdetails = tasksdetails;
	}


	public User getPostedby() {
		return postedby;
	}


	public void setPostedby(User postedby) {
		this.postedby = postedby;
	}
	
}
