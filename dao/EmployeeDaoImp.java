package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Scanner;

import com.Connection.Employee;
import com.Exception.EmployeeNotFoundException;
import com.util.DBConnection;

public class EmployeeDaoImp implements EmployeeDao {

	Scanner sc = new Scanner(System.in);

	@Override
	public void save(Employee emp) {
		String sql = "Insert into emp(id,name,department,sal) values(?,?,?,?)";
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, emp.getId());
			ps.setString(2, emp.getName());
			ps.setString(3, emp.getDepartment());
			ps.setDouble(4, emp.getSal());
			ps.executeUpdate();
System.out.println("data saved");
		} catch (Exception e) {
			System.out.println("Save Failed: " + e.getMessage());
			;
		}
	}

	@Override
	public List<Employee> findAll() {
		String sql = "select * from emp";
		List<Employee> li = null;
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet res = ps.executeQuery();
			while (res.next()) {
				System.out.println("ID: "+res.getInt(1)+" Name: "+res.getString(2));
			}
		} catch (Exception e) {
			System.out.println();
		}
		return li;

	}

	@Override
	public Employee findById(int id) throws EmployeeNotFoundException {
		System.out.println("Enter the emp id:");
		int empid = sc.nextInt();
		String sql = "select * from emp where id=?";
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, empid);
			ResultSet res = ps.executeQuery();
			return (Employee) res;
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}

	@Override
	public void update(Employee employee) throws EmployeeNotFoundException {
		System.out.println("Update employee");
		System.out.println("Enter emp updating name");
		String str=sc.next();
		
		String sql = "update emp set name=? where id=?";
		try (Connection con = DBConnection.getConnection()) {
			PreparedStatement ps=con.prepareStatement(sql);
			int rows=ps.executeUpdate();
			System.out.println( "no of rows effected "+rows);
		} catch (Exception e) {
		}

	}

	@Override
	public void deleteById(int id) throws EmployeeNotFoundException {
		// TODO Auto-generated method stub

	}

}
