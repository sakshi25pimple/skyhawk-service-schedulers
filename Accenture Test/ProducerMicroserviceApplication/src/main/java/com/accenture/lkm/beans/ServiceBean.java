package com.accenture.lkm.beans;

import java.util.Date;

public class ServiceBean {
	
	private Integer serviceId;
	private String firstName;
	private String emailId;
	private String mobileNo;
	private String city;
	private String address;
	private String serviceType;
	private String productCategory;
	private Date purchaseDate;
	private String issueDescription;
	
	
	
	public ServiceBean() {

	}



	public ServiceBean(Integer serviceId, String firstName, String emailId, String mobileNo, String city,
			String address, String serviceType, String productCategory, Date purchaseDate, String issueDescription) {
		this.serviceId = serviceId;
		this.firstName = firstName;
		this.emailId = emailId;
		this.mobileNo = mobileNo;
		this.city = city;
		this.address = address;
		this.serviceType = serviceType;
		this.productCategory = productCategory;
		this.purchaseDate = purchaseDate;
		this.issueDescription = issueDescription;
	}



	public Integer getServiceId() {
		return serviceId;
	}



	public void setServiceId(Integer serviceId) {
		this.serviceId = serviceId;
	}



	public String getFirstName() {
		return firstName;
	}



	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}



	public String getEmailId() {
		return emailId;
	}



	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}



	public String getMobileNo() {
		return mobileNo;
	}



	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}



	public String getCity() {
		return city;
	}



	public void setCity(String city) {
		this.city = city;
	}



	public String getAddress() {
		return address;
	}



	public void setAddress(String address) {
		this.address = address;
	}



	public String getServiceType() {
		return serviceType;
	}



	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}



	public String getProductCategory() {
		return productCategory;
	}



	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}



	public Date getPurchaseDate() {
		return purchaseDate;
	}



	public void setPurchaseDate(Date purchaseDate) {
		this.purchaseDate = purchaseDate;
	}



	public String getIssueDescription() {
		return issueDescription;
	}



	public void setIssueDescription(String issueDescription) {
		this.issueDescription = issueDescription;
	}



	@Override
	public String toString() {
		return "ServiceBean [serviceId=" + serviceId + ", firstName=" + firstName + ", emailId=" + emailId
				+ ", mobileNo=" + mobileNo + ", city=" + city + ", address=" + address + ", serviceType=" + serviceType
				+ ", productCategory=" + productCategory + ", purchaseDate=" + purchaseDate + ", issueDescription="
				+ issueDescription + "]";
	}




	public String getServiceType1() {
		// TODO Auto-generated method stub
		return serviceType;
	}
	


}
