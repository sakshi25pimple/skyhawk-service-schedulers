package com.accenture.lkm.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.accenture.lkm.beans.ServiceBean;
import com.accenture.lkm.entity.ServiceEntity;

@Repository
public class ServiceDAOWrapperImpl {
	
	@Autowired
	private ServiceDao serviceDao;
	
	public String addService(ServiceBean serviceBean) {
		ServiceEntity entity =convertBeanToEntity(serviceBean);
		serviceDao.save(entity);
		
		String serviceType = serviceBean.getServiceType1();
		String productCategory = serviceBean.getProductCategory();
		String message="";
		
		if("DI".equalsIgnoreCase(serviceType))
		{
			message = "Thankyou for choosing our service. you will get free service for this request as product is under Warranty.";
			
		}else if("RE".equalsIgnoreCase(productCategory)) {
			message = "Thankyou for chooosing our service . you need to pay Rs.500";
		}else if("T".equalsIgnoreCase(productCategory))
		{
			message = "Thankyou for choosing our service. you need to pay Rs.400";
		}else if("H".equalsIgnoreCase(productCategory)) {
			message = "Thankyou for choosing our service. you need to pay Rs.600";
		}else if("D".equalsIgnoreCase(productCategory)) {
			message = "Thankyou for choosing our service. you need to pay Rs.700";
		}else {
			message = "Thankyou for choosing our service.";
		
	} 
		return message;
	}
   
	public List<ServiceBean> getServiceList(){
		Iterable<ServiceEntity> entities = serviceDao.findAll();
		List<ServiceBean> beans = new ArrayList<>();
		for(ServiceEntity entity : entities) {
			beans.add(convertEntityToBean(entity));
		}
		return beans;
	}
	
	public List<ServiceBean> getServiceList(String email){
		List<ServiceEntity> entities = serviceDao.getServiceList(email);
		List<ServiceBean> beans = new ArrayList<>();
		for(ServiceEntity entity : entities) {
			beans.add(convertEntityToBean(entity));
		}
		return beans;
	}
	
	public ServiceEntity convertBeanToEntity(ServiceBean bean) {
		ServiceEntity entity = new ServiceEntity();
		BeanUtils.copyProperties(bean, entity);
		return entity;
	}
	
	public ServiceBean convertEntityToBean(ServiceEntity entity) {
		ServiceBean bean = new ServiceBean();
		BeanUtils.copyProperties(entity, bean);
		return bean;
	}
	
	
	


}
