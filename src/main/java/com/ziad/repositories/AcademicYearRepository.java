package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
@Repository
public interface AcademicYearRepository extends JpaRepository<AcademicYear,Long>{

	@Query("select a from AcademicYear a where a.academic_year = :year")
	AcademicYear getAcademicYear(@Param("year") int year);	
}
