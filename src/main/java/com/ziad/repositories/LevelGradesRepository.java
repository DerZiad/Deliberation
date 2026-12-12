package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.AcademicYear;
import com.ziad.models.Level;
import com.ziad.models.LevelGrade;
import com.ziad.models.compositeid.ComposedLevelGrade;
@Repository
public interface LevelGradesRepository extends JpaRepository<LevelGrade, ComposedLevelGrade> {
	@Query("select n from LevelGrade n where n.idComposed.level =:level and  n.academicYear = :year")
	List<LevelGrade> getLevelGradeYear(@Param("level") Level level,@Param("year") AcademicYear year);

}
