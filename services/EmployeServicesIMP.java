package com.services;

import java.util.List;

import com.Connection.Employee;
import com.Exception.EmployeeNotFoundException;
import com.dao.EmployeeDao;
import com.dao.EmployeeDaoImp;

public class EmployeServicesIMP implements EmployeServices {
	EmployeeDao empin=new EmployeeDaoImp();
	
	
	@Override
	public void Empsave(Employee employee) {
		empin.save(employee);
	}

	@Override
	public List<Employee> EmpfindAll() {
		return empin.findAll();
	}

	@Override
	public Employee EmpfindById(int id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		return empin.findById(id);
	}

	@Override
	public void Empupdate(Employee employee) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		empin.update(employee);
		
	}

	@Override
	public void EmpdeleteById(int id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub
		empin.deleteById(id);
		
	}

}
