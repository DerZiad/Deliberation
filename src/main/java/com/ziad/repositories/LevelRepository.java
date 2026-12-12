package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ziad.models.Level;
import com.ziad.models.Program;
@Repository
public interface LevelRepository extends JpaRepository<Level, Long>{
	/*
	@Query("select e from Level e where e.level_label = :level_label")
	List<Level> getLevelsByLabel(@Param("level_label")String level_label);
	*/
	@Query("select s from Level s where program=:x")
	List<Level> getLevelByProgram(@Param("x")Program program);
	/*
	@Transactional
	@Modifying
	@Query("update Level s set s.graduating=:a where s.id_level=:g")
	void activerGraduating(@Param("g")int id_ia,@Param("a")int graduating);*/
	
}
