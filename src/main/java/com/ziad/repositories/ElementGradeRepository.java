package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Program;
import com.ziad.models.CourseModule;
import com.ziad.models.ElementGrade;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;
@Repository
public interface ElementGradeRepository extends JpaRepository<ElementGrade, ComposedPedagogicalEnrollment> {

	@Query("select n from ElementGrade n where n.idComposed.element = :element and  n.academic_year = :year")
	List<ElementGrade> getElementGradeYear(@Param("element") Element element,@Param("year") AcademicYear year);
	
	@Query("select n from ElementGrade n where n.idComposed.element.module.semester.level = :level and  n.academic_year = :year")
	List<ElementGrade> getElementGradeYearLevel(@Param("level") Level level,@Param("year") AcademicYear year);
	
	@Query("select n from ElementGrade n where n.idComposed.element.module.semester =:semester and  n.academic_year = :year")
	List<ElementGrade> getElementGradeYearSemester(@Param("semester")Semester semester,@Param("year") AcademicYear year);
	
	@Query("select n from ElementGrade n where n.idComposed.element.module = :module and  n.academic_year = :year")
	List<ElementGrade> getElementGradeYearModule(@Param("module") CourseModule module,@Param("year") AcademicYear year);
	
	@Query("select n from ElementGrade n where n.idComposed.element.module.semester.level.program =:program and  n.academic_year = :year")
	List<ElementGrade> getElementGradeYearProgram(@Param("program")Program module,@Param("year") AcademicYear year);
	
}
