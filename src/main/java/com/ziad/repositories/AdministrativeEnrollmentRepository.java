package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Student;
import com.ziad.models.Program;
import com.ziad.models.AdministrativeEnrollment;
import com.ziad.models.CourseModule;
import com.ziad.models.Semester;
import com.ziad.models.compositeid.ComposedAdministrativeEnrollment;
@Repository
public interface AdministrativeEnrollmentRepository extends JpaRepository<AdministrativeEnrollment, ComposedAdministrativeEnrollment>{
	/*
	@Query("select s from AdministrativeEnrollment s")
	List<AdministrativeEnrollment> getAllEnrollmentsAdministrative();
	
	@Query("select s from AdministrativeEnrollment s where programs=:x")
	List<AdministrativeEnrollment> getEnrollmentsAdministrativeByProgram(@Param("x")Program f);
	
	
	@Query("select count(*) from AdministrativeEnrollment s where s.programs=:x")
	int getNumIaByProgram(@Param("x")Program program);
	
	@Transactional
	@Modifying
	@Query("update AdministrativeEnrollment s set s.academic_year=:a, s.date_pre_enrollment=:b, s.date_valid_enrollment=:c, s.student=:d, s.programs=:e, s.operator=:f where s.id_ia=:g")
	void updateAdministrativeEnrollment(@Param("g")int id_ia,@Param("a")String academic_year,@Param("b")Date date_pre_enrollment,@Param("c")Date date_valid_enrollment,@Param("d")Student student,@Param("e")Program programs_id_program,@Param("f")String operator);
	*/
	
	@Query("select ia from AdministrativeEnrollment ia where ia.composite_association_id.program =:program")
	public List<AdministrativeEnrollment> listAdministrativeEnrollmentsByProgram(@Param("program")Program program);
	
	@Query("select ia from AdministrativeEnrollment ia,PedagogicalEnrollment ip where ia.composite_association_id.student = ip.id_pedagogical_enrollment.student and ip.id_pedagogical_enrollment.element.module=:module")
	public List<AdministrativeEnrollment> listAdministrativeEnrollmentsByModule(@Param("module")CourseModule module);
	
	@Query("select ia from AdministrativeEnrollment ia,PedagogicalEnrollment ip where ia.composite_association_id.student = ip.id_pedagogical_enrollment.student and ip.id_pedagogical_enrollment.element.module.semester=:semester")
	public List<AdministrativeEnrollment> listAdministrativeEnrollmentsBySemester(@Param("semester")Semester semester);
	
	@Query("delete from AdministrativeEnrollment ia where ia.composite_association_id.program =:program and ia.composite_association_id.student =:student")
	public void deleteAdministrativeEnrollment(@Param("program")Program program,@Param("student")Student student);
}
