package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.controller.CollegeOperationsController;
import com.nt.model.Employee;

@Component
public class RealtimeDIRunners implements CommandLineRunner {
@Autowired
private CollegeOperationsController controller;

	@Override
	public void run(String... args) throws Exception {
		// invoke the b.methode on controller class object 
		
		try {
			List<Employee> list = controller.showEmployeesByDesgs("CLERK","MANAGER","SALESMAN");
			list.forEach(emp ->{
				System.out.println(emp);
			});
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}

}
