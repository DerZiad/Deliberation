package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.CourseModule;
import com.ziad.models.ModuleGrade;
import com.ziad.models.compositeid.ComposedModuleGrade;
@Repository
public interface ModuleGradesRepository extends JpaRepository<ModuleGrade, ComposedModuleGrade> {
	
	@Query("select n from ModuleGrade n where n.idComposed.module=:module and n.state='REGULAR' and n.deliberation.academicYear =:year")
	public List<ModuleGrade> listModuleGradesByYearRegular(@Param("module")CourseModule module,@Param("year")AcademicYear year);
	
	@Query("select n from ModuleGrade n where n.idComposed.module=:module and n.state='REGULAR' and n.deliberation.academicYear =:year")
	public List<ModuleGrade> listModuleGradesByYearRetake(@Param("module")CourseModule module,@Param("year")AcademicYear year);

	@Query("select n from ModuleGrade n where n.idComposed.module = :module and  n.academicYear = :year")
	List<ModuleGrade> getModuleGradeYear(@Param("module") CourseModule module,@Param("year") AcademicYear year);
	
	}
