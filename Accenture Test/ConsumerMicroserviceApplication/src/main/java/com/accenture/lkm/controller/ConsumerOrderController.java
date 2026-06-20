package com.accenture.lkm.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.accenture.lkm.beans.ServiceBean;

@RestController
@RequestMapping("/consumer")
public class ConsumerOrderController {
	
	private final RestTemplate restTemplate = new RestTemplate();
	private final String PRODUCER_BASE_URL = "http://localhost:8090/orders";
	
	@PostMapping("/postOrder")
	public ResponseEntity<?> postOrderFromConsumer(@RequestBody ServiceBean orderbean){
		String targetUrl = PRODUCER_BASE_URL + "/placeOrder";
		ResponseEntity<ServiceBean> response = restTemplate.postForEntity(targetUrl, orderbean, ServiceBean.class);
		return new ResponseEntity<>(response.getBody(), response.getStatusCode());
	}

	 @SuppressWarnings("rawtypes")
	 @GetMapping("/getOrders")
	 public ResponseEntity<List> getOrdersFromConsumer(){
		 String targetUrl = PRODUCER_BASE_URL + "/fetchOrders";
		 ResponseEntity<List> response = restTemplate.getForEntity(targetUrl, List.class);
		 return new ResponseEntity<>(response.getBody(), response.getStatusCode());
		 
	 }
}
