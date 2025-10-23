package com.Controller;

import com.Connection.Employee;
import com.services.EmployeServices;
import com.services.EmployeServicesIMP;
import java.util.*;
public class EmployeeAPP {

	public static void main(String[] args) {
		EmployeServices emp=new EmployeServicesIMP();
		
//		emp.Empsave(new Employee(12,"Rajesh","DS",200));
		emp.EmpfindAll();
		

	}

}
