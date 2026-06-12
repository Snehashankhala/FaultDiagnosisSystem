package com.sneha.fault_diagnosis.repository;

import com.sneha.fault_diagnosis.model.FaultLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaultRepository extends JpaRepository<FaultLog, Long> {

}