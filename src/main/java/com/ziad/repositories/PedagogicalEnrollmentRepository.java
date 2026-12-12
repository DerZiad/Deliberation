package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.Element;
import com.ziad.models.Level;
import com.ziad.models.Student;
import com.ziad.models.PedagogicalEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedPedagogicalEnrollment;

@Repository
public interface PedagogicalEnrollmentRepository
		extends JpaRepository<PedagogicalEnrollment, ComposedPedagogicalEnrollment> {

	@Query("select s from PedagogicalEnrollment s where s.id_pedagogical_enrollment.student=:x")
	List<PedagogicalEnrollment> getEnrollmentsPedagogicalByStudent(@Param("x") Student student);

	@Query("select s from PedagogicalEnrollment s where s.id_pedagogical_enrollment.element=:x")
	List<PedagogicalEnrollment> getEnrollmentsPedagogicalByElement(@Param("x") Element element);

	@Query("select s.id_pedagogical_enrollment.student from PedagogicalEnrollment s where s.id_pedagogical_enrollment.element=:x and s.academic_year =:a")
	List<Student> getStudentsByElementAndAcademicYear(@Param("x") Element element,@Param("a")AcademicYear year);
	
	@Query("select s from PedagogicalEnrollment s where s.id_pedagogical_enrollment.element=:x and s.academic_year =:a")
	List<PedagogicalEnrollment> getEnrollmentPedagogicalByElementAndAcademicYear(@Param("x") Element element,@Param("a")AcademicYear year);

	@Query("select s from PedagogicalEnrollment s where s.academic_year =:year and s.id_pedagogical_enrollment.element.module =:module")
	List<PedagogicalEnrollment> getPedagogicalEnrollmentByModule(@Param("module") CourseModule module,@Param("year")AcademicYear year);
	
	@Query("select  s from PedagogicalEnrollment s where s.academic_year =:year and s.id_pedagogical_enrollment.element.module.semester =:semester ")
	List<PedagogicalEnrollment> getPedagogicalEnrollmentBySemester(@Param("semester") Semester semester,@Param("year")AcademicYear year);
	
	@Query("select  s from PedagogicalEnrollment s where s.academic_year =:year and s.id_pedagogical_enrollment.element.module.semester.level =:level ")
	List<PedagogicalEnrollment> getPedagogicalEnrollmentByLevel(@Param("level") Level level,@Param("year")AcademicYear year);

	@Query("select s from Semester s,PedagogicalEnrollment i where i.id_pedagogical_enrollment.element.module.semester=s and i.id_pedagogical_enrollment.student=:student")
	List<Semester> getSemestersByStudent(@Param("student")Student student);

	@Query("select s.id_pedagogical_enrollment.student from PedagogicalEnrollment s where s.id_pedagogical_enrollment.element=:x and s.academic_year =:a")
	List<Student> getStudentByElementAndAcademicYear(@Param("x") Element element,@Param("a")AcademicYear year);
}
