package com.Customer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Customer.Dao.CustomerDao;
import com.Customer.Entity.CustomerEntity;

@Service
public class CustomerService {
@Autowired
CustomerDao md;
public String postAll(CustomerEntity a) {
	return md.postAll(a);
}
public Integer get(Integer a) {
	return md.get(a);
}
}
