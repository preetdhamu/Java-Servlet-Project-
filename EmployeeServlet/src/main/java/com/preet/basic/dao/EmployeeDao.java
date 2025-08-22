package com.preet.basic.dao;
import java.sql.SQLException;
import java.util.*;
import com.preet.basic.model.Employee;
import com.preet.basic.model.Response;


public interface EmployeeDao {
	Response<Employee> addRecord(Employee employee) ;  
	
	Response<Integer> deleteRecord(Integer empId) ;
	
	Response<List<Employee>> showAllRecords()  ;
	
	Response<Employee> searchRecord(Integer empId) ;
	
	Response<List<Employee>> searchAllRecord(String empName) ;
	
	
	 Response<Employee> updateRecord(Employee employee);
}
