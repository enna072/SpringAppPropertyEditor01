package com.enna.beans;



public class Employee {
	private int eno;
	private String ename;
	private float esal;
	private EmployeeAddress eaddr;
	public int getEno() {
		return eno;
	}
	
	
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public float getEsal() {
		return esal;
	}
	public void setEsal(float esal) {
		this.esal = esal;
	}
	public EmployeeAddress getEaddr() {
		return eaddr;
	}
	public void setEaddr(EmployeeAddress eaddr) {
		this.eaddr = eaddr;
	}
	
	public void getEmployeeDetails() {
		System.out.println("Employee No:"+eno);
		System.out.println("Employee name:"+ename);
		System.out.println("Employee salary:"+esal);
		eaddr.addressDetails();
	}
}
