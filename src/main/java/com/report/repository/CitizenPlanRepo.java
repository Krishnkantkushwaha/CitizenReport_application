package com.report.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import com.report.entity.CitizenPlan;

@Repository
public interface CitizenPlanRepo extends JpaRepository<CitizenPlan, Long>
{
	@Query("select distinct(planName) from CitizenPlan c")
	public List<String> getPlanName();
	
	@Query("select distinct(planStatus) from CitizenPlan c")
	public List<String> getPlanStatus();
	
	@Query("""
	        SELECT c FROM CitizenPlan c
	        WHERE (:planName IS NULL OR :planName = ''
	               OR c.planName = :planName)

	        AND (:planStatus IS NULL OR :planStatus = ''
	             OR c.planStatus = :planStatus)

	        AND (:gender IS NULL OR :gender = ''
	             OR c.gender = :gender)

	        AND (:startDate IS NULL
	             OR c.planStartDate >= :startDate)

	        AND (:endDate IS NULL
	             OR c.planStartDate <= :endDate)
	        """)
	    List<CitizenPlan> searchPlans(
	        @Param("planName") String planName,
	        @Param("planStatus") String planStatus,
	        @Param("gender") String gender,
	        @Param("startDate") LocalDate startDate,
	        @Param("endDate") LocalDate endDate
	    );
	
}
