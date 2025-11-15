package com.Customer.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Customer.Entity.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity,Integer>{
@Query(value="SELECT branch FROM customerdb.customertable WHERE ifsc_code=?1",nativeQuery=true)
public Integer get(Integer a);
}


