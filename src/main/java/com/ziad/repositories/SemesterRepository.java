package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.Semester;

@Repository
public interface SemesterRepository extends JpaRepository<Semester, Long> {
	/*
	 * @Query("select s from Semester s") List<Semester> getAllSemester();
	 */
	@Query("select s from Semester s,Level e,Program f where s.level = e.id_level and f.id_program=e.program and f =:x")
	List<Semester> getSemestersByProgram(@Param("x") Program program);

	/*
	 * @Query("select s from Semester s where program=:x") List<Semester>
	 * getSemesterByProgram(@Param("x")Program program);
	 */
	@Query("select s from Semester s where level = :level")
	List<Semester> getSemesterByLevel(@Param("level") Level level);
	/*
	 * @Query("select s from Semester s where program=:x and semester_label=:y")
	 * Semester getSemesterByProgramAndLabel(@Param("x")Program
	 * program,@Param("y")String semester_label);
	 */
	
	@Query("select s from Semester s where s.level.program = :program")
	List<Semester> getSemesterOrderProgram(@Param("program") Program program);	
}
