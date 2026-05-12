package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDAO;
import com.nt.model.Employee;
@Service("empService")	
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
	@Autowired
	private IEmployeeDAO empDAO;
	
	public EmployeeMgmtServiceImpl()
	{
		System.out.println("EmployeeMgmtServiceImpl :: 0 -Param Constructore()   ");
	}

	@Override
	public List<Employee> fetchEmployeesByDesg(String desg1, String desg2, String desg3) throws Exception {
		
		System.out.println("EmployeeMgmtServiceImpl.fetchEmployeesByDesg()");
		// use DAo
		List<Employee> list = empDAO.getEmpsByDesgs(desg1, desg2, desg3);
		
	
		
		return list;
	}

}
