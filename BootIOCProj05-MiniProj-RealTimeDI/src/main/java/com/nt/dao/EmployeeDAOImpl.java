package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;


@Repository("empDAO")
public class EmployeeDAOImpl implements IEmployeeDAO {
	
	private static final String GET_EMPS_BY_DESGS="SELECT EMPNO,ENAME, JOB, SAL FROM EMP WHERE JOB IN(?,?,?) ORDER BY JOB";

	@Autowired
	private DataSource ds;
	
	@Override
	public List<Employee> getEmpsByDesgs(String desg1, String desg2, String desg3) throws Exception {
		
		System.out.println("EmployeeDAOImpl.getEmpsByDesgs()-connection"+ds.getClass());
		
		List<Employee> liste=null; 
		
		try(Connection con=ds.getConnection();
				PreparedStatement ps = con.prepareStatement(GET_EMPS_BY_DESGS);){
			
		}catch(SQLException sq) {
			sq.printStackTrace();
			throw sq;
		}catch(Exception e) {
			e.printStackTrace(); 
			throw e;
		}
		// TODO Auto-generated method stub
		return null;
	}

}
