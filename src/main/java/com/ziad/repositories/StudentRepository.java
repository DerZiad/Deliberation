package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Student;
import com.ziad.models.CourseModule;
import com.ziad.models.User;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	@Query("select s from Student s where s.massar_edu =:massar_edu and s.first_name_fr =:name and s.last_name_fr =:firstname")
	List<Student> listStudentByMassarNameFirstname(@Param("massar_edu") String massar_edu, @Param("name") String name,
			@Param("firstname") String firstname);

	@Query("select e from Student e,PedagogicalEnrollment i where i.id_pedagogical_enrollment.student = e and i.id_pedagogical_enrollment.element.module=:module ")
	List<Student> listStudentByModule(@Param("module") CourseModule module);
	
	@Query("select e from Student e where e.user = :user")
	Student getStudentByUser(@Param("user")User user);

}
