package com.accenture.lkm;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.accenture.lkm.beans.ServiceBean;

@SpringBootApplication
public class Application {

	private static final String URL = "http://localhost:8090";

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		Application app = context.getBean(Application.class);

		app.createServiceRequest();
		app.createServiceRequest();

		app.getServiceRequestByEmail();
	}

	private void getServiceRequestByEmail() {
		// TODO Auto-generated method stub

	}

	private void createServiceRequest() {
		RestTemplate restTemplate = new RestTemplate();

		ServiceBean serviceBean = new ServiceBean("Ankit", "John@gmail.com", "932456789", "Pune", "Maharashtra", "RE",
				"R", new Date(), "Refrigerator part repair");

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<ServiceBean> request = new HttpEntity<>(serviceBean, headers);
		ResponseEntity<String> response = restTemplate.postForEntity(URL + "/saveService", request, String.class);

		System.out.println("Service Request placed with service Id 1!" + response.getBody());
	}

	public void getAllServiceRequest() {
		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<ServiceBean[]> response = restTemplate.getForEntity(URL + "/viewService", ServiceBean[].class);
		List<ServiceBean> list = Arrays.asList(response.getBody());
		System.out.println("Service Details are:" + list);
	}

	public void getServeRequestByEmail() {
		RestTemplate restTemplate = new RestTemplate();
		String email = "John@gmail.com";

		System.out.println("Testing getServiceRequestByEmail-----");

		ResponseEntity<ServiceBean[]> resonse = restTemplate.exchange(URL + "/viewService/" + email, HttpMethod.GET,
				null, ServiceBean[].class);

		List<ServiceBean> list = Arrays.asList(resonse.getBody());
		System.out.println("Service Details are:" + list);

	}
}
