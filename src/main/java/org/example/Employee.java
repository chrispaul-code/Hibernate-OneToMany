package org.example;


import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    public String getEmployeeName(String google) {
        return employeeName;
    }



    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    @Id
    private int employeeId;
    private String employeeName;
    private int Salary;

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }


}
