package com.ziad.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Professor;
import com.ziad.models.User;
@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long>{
	 @Query("select p from Professor p where p.user = :user")
	 public Professor getProfessorByUser(@Param("user") User user);
}
