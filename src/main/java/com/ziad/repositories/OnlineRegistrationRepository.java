package com.ziad.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ziad.models.OnlineRegistration;
@Repository
public interface OnlineRegistrationRepository extends JpaRepository<OnlineRegistration, Long>{
	/*
	@Query("select s from OnlineRegistration s")
	List<OnlineRegistration> getAllOnlineRegistrations();
	*/
	@Query("select s from OnlineRegistration s where s.accepted=1")
	List<OnlineRegistration> getAllOnlineRegistrationsAccepted();
	/*
	@Query("select s from OnlineRegistration s where s.accepted!=0 and s.first_name_fr=:x and s.last_name_fr=:y")
	OnlineRegistration findByNameAccepted(@Param("x")String first_name_fr,@Param("y")String last_name_fr);
	
	List<OnlineRegistration> findById(int ID);
	void deleteById(int ID);
	
	@Transactional
	@Modifying
	@Query("update OnlineRegistration s set s.accepted=:y where s.id=:x")
	void updateAcceptation(@Param("x")int id,@Param("y")int accepted);*/
	
}
