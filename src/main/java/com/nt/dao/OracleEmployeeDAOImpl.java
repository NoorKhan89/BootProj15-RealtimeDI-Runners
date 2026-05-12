package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;
@Repository("ora_empDAO")
@Profile({"uat","prod"})
public class OracleEmployeeDAOImpl implements IEmployeeDAO {
	
	private static final String GET_EMPS_BY_DEGS ="SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMP WHERE JOB IN(?, ?, ?) ORDER BY JOB";

	@Autowired
	private DataSource ds;
	
	public OracleEmployeeDAOImpl()
	{
		System.out.println("OracleEmployeeDAOImpl() :: 0- param Constructore()");
	}
	

	@Override
	public List<Employee> getEmpsByDesgs(String desg1, String desg2, String desg3) throws Exception {
		System.out.println("OracleEmployeeDAOImpl.getEmpsByDesgs() ::"+ds.getClass());
		List<Employee> list = null;
		
		try (Connection con = ds.getConnection();
		
			PreparedStatement ps = con.prepareStatement(GET_EMPS_BY_DEGS)){
			
			System.out.println("DS Object class name "+ds.getClass());
			
			// set values he quesry 
			ps.setString(1, desg1); ps.setString(2, desg2);ps.setString(3, desg3);
			//excute query and copy the Result Set of object 
			try (ResultSet rs = ps.executeQuery())
			{
				list =new ArrayList <Employee>();
				while(rs.next())
				{
					//copy each record  to Employee clas obj
					Employee emp = new Employee();
					emp.setEmpno(rs.getInt(1));
					emp.setEname(rs.getString(2));
					emp.setDesg(rs.getString(3));
					emp.setSalary(rs.getDouble(4));
					emp.setDeptno(rs.getInt(5));
					
					// Add each employee of class object  list collection
					list.add(emp);	
				}
			} 
		} 
		catch (SQLException se) {
			se.printStackTrace();
			throw se;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw e;
			
		}
		
		return list;
	}

}
