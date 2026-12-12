package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Institution;
import com.ziad.models.Program;
@Repository
public interface ProgramRepository extends JpaRepository<Program, Long>{
	/*
	@Query("select s from Program s")
	List<Program> getAllProgram();
	*/
	@Query("select f from Program f where f.institution = :institution")
	List<Program> getProgramsByInstitution(@Param("institution") Institution institution);
	
}
