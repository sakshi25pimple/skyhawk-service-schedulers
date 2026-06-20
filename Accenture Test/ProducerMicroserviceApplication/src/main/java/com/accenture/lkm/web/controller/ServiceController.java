package com.accenture.lkm.web.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.lkm.beans.ServiceBean;
import com.accenture.lkm.dao.ServiceDAOWrapperImpl;

@RestController
@RequestMapping("/orders")
public class ServiceController {

	@Autowired
	private ServiceDAOWrapperImpl daoWrapper;

	@PostMapping("/saveService")
	public ResponseEntity<String> saveServiceRequest(@Valid @RequestBody ServiceBean serviceBean, Errors errors) {
		if (errors.hasErrors()) {
			StringBuilder msg = new StringBuilder();
			errors.getAllErrors().forEach(e -> msg.append(e.getDefaultMessage()).append("; "));
			return new ResponseEntity<>(msg.toString(), HttpStatus.BAD_REQUEST);
		}
		String message = daoWrapper.addService(serviceBean);
		return new ResponseEntity<>(message.toString(), HttpStatus.CREATED);
	}

	@GetMapping("/viewService")
	public ResponseEntity<List<ServiceBean>> getAllServiceAppointments() {
		List<ServiceBean> list = daoWrapper.getServiceList();
		if (list == null || list.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	@GetMapping("/viewService{email}")
	public ResponseEntity<List<ServiceBean>> getServiceRequestByEmail(@PathVariable("email") String email) {
		List<ServiceBean> list = daoWrapper.getServiceList(email);
		if (list == null || list.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
}
