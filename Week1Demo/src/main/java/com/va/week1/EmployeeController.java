package com.va.week1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;

//@RestController

@Controller
public class EmployeeController {


    @Autowired
    private EmployeeRepository empRepository;

    
    @RequestMapping("/index")
    public String home()
    {
    return "index";
    }

    @PostMapping("/add")
public @ResponseBody String add(@RequestParam("empId") int empId,
@RequestParam("empName") String empName,

    @RequestParam("jobTitle") String jobTitle,
    @RequestParam("salary") double salary,
    @RequestParam("deptNo") int deptNo)
{
Employee employee=new Employee(empId,empName,jobTitle,salary,deptNo);
empRepository.save(employee);  /// adds to DB!. 
/* 
 * drafting an insert query to DB !. 
 */
return "An employee info added";
}

    
	
}
