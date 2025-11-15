package com.Customer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Customer.Entity.CustomerEntity;
import com.Customer.Service.CustomerService;

@RestController
@RequestMapping(value="/customer/api")
public class CustomerController {
@Autowired
CustomerService ms;
@PostMapping(value="/postvalue")
public String postAll(@RequestBody CustomerEntity a) {
	return ms.postAll(a);
}
@GetMapping("/get/{a}")
public Integer get(@PathVariable Integer a) {
	return ms.get(a);
}
}
