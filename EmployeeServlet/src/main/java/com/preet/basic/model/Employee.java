package com.preet.basic.model;

public class Employee {
	private Integer empNo;
	private String empName;
	private Double empSal;
	
	
	
	@Override
	public String toString() {
	    return String.format("ID: %-5d | Name: %-20s | Salary: %.2f", empNo, empName, empSal);
	}
	
	
	public Integer getEmpNo() {
		return empNo;
	}
	public void setEmpNo(Integer empNo) {
		this.empNo = empNo;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Double getEmpSal() {
		return empSal;
	}
	public void setEmpSal(Double empSal) {
		this.empSal = empSal;
	}
	
	

}
