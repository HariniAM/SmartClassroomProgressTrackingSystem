package com.example.SmartClassroom.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.SmartClassroom.DTO.TaskDTO;
import com.example.SmartClassroom.Entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task,Integer> {

	boolean existsByTaskname(String taskgiven);

	Task findByTaskname(String taskgiven);
	
	@Query("SELECT new com.example.SmartClassroom.DTO.TaskDTO(t.taskname , t.postedby) FROM Task t")
	List<TaskDTO> listTasks();


}
