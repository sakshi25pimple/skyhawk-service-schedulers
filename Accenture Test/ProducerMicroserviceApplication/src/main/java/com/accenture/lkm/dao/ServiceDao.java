package com.accenture.lkm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.accenture.lkm.entity.ServiceEntity;

public interface ServiceDao extends CrudRepository<ServiceEntity, Integer> {

	@Query("Select s From ServiceEntity s WHERE s.emailId = :email")
	List<ServiceEntity> getServiceList(@Param("email") String email);
}
