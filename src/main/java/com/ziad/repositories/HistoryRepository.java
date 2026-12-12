package com.ziad.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ziad.models.History;
@Repository
public interface HistoryRepository extends JpaRepository<History, Long>{

}
