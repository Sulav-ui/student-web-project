package com.shiva.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.shiva.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	boolean existsByEmail(String email);

//active records have to fetch
	@Query("from Employee where isDeleted=false")
	List<Employee> fetchAllActiveRecords();
	
	@Query("from Employee where isDeleted=false and eid=:eid")
	Optional<Employee> fetchSpecificEmployee(@Param("eid") long eid);


}
