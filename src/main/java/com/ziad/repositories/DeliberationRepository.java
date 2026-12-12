package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.Deliberation;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.CourseModule;
import com.ziad.models.Semester;

@Repository
public interface DeliberationRepository extends JpaRepository<Deliberation, Long> {
	@Query("select d from Deliberation d where d.module =:module and academicYear =:year")
	List<Deliberation> getDeliberationByModuleAcademicYear(@Param("module") CourseModule module,
			@Param("year") AcademicYear year);

	@Query("select d from Deliberation d where d.semester =:semester and academicYear =:year")
	List<Deliberation> getDeliberationBySemesterAcademicYear(@Param("semester") Semester semester,
			@Param("year") AcademicYear year);

	@Query("select d from Deliberation d where d.level =:level and academicYear =:year")
	List<Deliberation> getDeliberationByLevelAcademicYear(@Param("level") Level Level,
			@Param("year") AcademicYear year);
	
	@Query("select d from Deliberation d where d.element =:element and academicYear =:year")
	List<Deliberation> getDeliberationByElementAcademicYear(@Param("element") Element Element,
			@Param("year") AcademicYear year);

}
