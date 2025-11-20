package com.example.SmartClassroom.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SmartClassroom.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

	boolean existsByUsername(String username);

	User findByUsername(String username);

	List<User> findByUserrole(String userrole);

}
