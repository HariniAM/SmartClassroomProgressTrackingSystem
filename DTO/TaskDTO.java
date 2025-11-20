package com.example.SmartClassroom.DTO;

import com.example.SmartClassroom.Entity.User;

public class TaskDTO {

	private String taskname;
	
	private User postedby;
	
	public TaskDTO(String taskname, User postedby) {
		this.taskname = taskname;
		this.postedby = postedby;
	}

	public String getTaskname() {
		return taskname;
	}

	public void setTaskname(String taskname) {
		this.taskname = taskname;
	}

	public User getPostedby() {
		return postedby;
	}

	public void setPostedby(User postedby) {
		this.postedby = postedby;
	}


	
}
