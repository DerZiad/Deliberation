package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.SemesterGrade;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedSemesterGrade;

@Repository
public interface SemesterGradesRepository extends JpaRepository<SemesterGrade, ComposedSemesterGrade>{

	@Query("select n from SemesterGrade n where n.idComposed.semester =:semester and  n.academicYear = :year")
	List<SemesterGrade> getSemesterGradeYear(@Param("semester") Semester semester,@Param("year") AcademicYear year);

}
