package com.excelr.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.excelr.ems.model.Leave;



@Repository
public interface LeaveRepository extends JpaRepository<Leave,Integer>{

    

}
