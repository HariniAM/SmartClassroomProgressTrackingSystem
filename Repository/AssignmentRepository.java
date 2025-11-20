package com.example.SmartClassroom.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SmartClassroom.Entity.Assignments;
import com.example.SmartClassroom.Entity.Task;
import com.example.SmartClassroom.Entity.User;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignments,Integer> {

	boolean existsByTaskgivenAndTaskgivenbyAndTaskgivento(Task task, User t, User s);

	Assignments findByTaskgiventoAndTaskgivenby(User taskgivento, User taskgiven);

}
