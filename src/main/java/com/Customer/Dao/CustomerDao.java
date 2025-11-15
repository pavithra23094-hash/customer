package com.Customer.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Customer.Entity.CustomerEntity;
import com.Customer.Repository.CustomerRepository;

@Repository
public class CustomerDao {
@Autowired
CustomerRepository mr;
public String postAll(CustomerEntity a) {
	mr.save(a);
	return "Saved Successfully";
}
public Integer get(Integer a) {
	return mr.get(a);
}
}
