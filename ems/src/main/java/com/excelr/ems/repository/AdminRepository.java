package com.excelr.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.excelr.ems.model.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer>
{


}
