package com.example.dairy.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dairy.model.Customer;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	List<Customer> findByDepartment_Id(Long departmentId);
}
