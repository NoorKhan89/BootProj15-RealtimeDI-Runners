package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Employee;
import com.nt.service.IEmployeeMgmtService;

@Controller("clgController")
public class CollegeOperationsController {
@Autowired	
private IEmployeeMgmtService empService;


public CollegeOperationsController()
{
	System.out.println("CollegeOperationsController  :: 0 - Param Cotructore() ");
}

public List<Employee> showEmployeesByDesgs(String desg1, String desg2, String desg3)throws Exception
{
	System.out.println("CollegeOperationsController.showEmployeesByDesgs()");
	List<Employee> list = empService.fetchEmployeesByDesg(desg1, desg2, desg3);
	
	return list;
	
}
}
