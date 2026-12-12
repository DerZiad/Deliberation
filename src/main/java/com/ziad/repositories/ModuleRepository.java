package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.CourseModule;
import com.ziad.models.Semester;
@Repository
public interface ModuleRepository extends JpaRepository<CourseModule, Long>{
	/*
	@Query("select m from Module m where m.professor = :professor")
	List<Module> getModulesByProfessor(@Param("professor") Professor professor);
	*/
	@Query("select s from CourseModule s where s.semester=:x")
	List<CourseModule> getModuleBySemester(@Param("x")Semester semester);
	/*
	@Query("select s from Module s")
	List<Module> getAllModules();
	
	@Query("select m from Module m, Semester s where m.semester = s.id_semester and s.program = :program")
	List<Module> getModulesByProgram(@Param("program") Program program);
	*/
	
	
}
