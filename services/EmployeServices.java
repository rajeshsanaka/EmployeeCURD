package com.services;

import java.util.List;

import com.Connection.Employee;
import com.Exception.EmployeeNotFoundException;

public interface EmployeServices {
	void Empsave(Employee  employee);
	List<Employee> EmpfindAll();
	Employee EmpfindById(int id) throws EmployeeNotFoundException;

    void Empupdate(Employee employee) throws EmployeeNotFoundException;

    void EmpdeleteById(int id) throws EmployeeNotFoundException;

}
