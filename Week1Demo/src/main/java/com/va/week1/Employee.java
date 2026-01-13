package com.va.week1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * Implemeting persistance mapping --- for ORM
 */

@Entity
@Table
public class Employee {

    public Employee(int empId, String empName, String jobTitle, double salary, int deptNo) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.jobTitle = jobTitle;
		this.salary = salary;
		this.deptNo = deptNo;
	}

	public Employee() {
		super();
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getDeptNo() {
		return deptNo;
	}

	public void setDeptNo(int deptNo) {
		this.deptNo = deptNo;
	}

	@Id
    @Column(name="empid")
	private int empId;
	
    @Column(name="empname")
    private String  empName;
    
    @Column(name="jobtitle")
    private String jobTitle;
    
    @Column(name="salary")
    private double salary;

    @Column(name="deptNo")
    private int deptNo;
	
}
