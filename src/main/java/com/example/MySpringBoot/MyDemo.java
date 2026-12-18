package com.example.MySpringBoot;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyDemo {

	@Autowired
	EmployeeRepo repo;

	@RequestMapping("/get")
	public ModelAndView get(@RequestParam(required = false) String value) {
		ModelAndView mv = new ModelAndView("getemp");
		if (value != null && !value.trim().isEmpty()) {
			value = value.trim();
			Employee emp;
			if (value.matches("\\d+")) {
				emp = repo.findById(Integer.parseInt(value)).orElse(new Employee());
			} else {
				List<Employee> list = repo.findByName(value);
				emp = list.isEmpty() ? new Employee() : list.get(0);
			}
			mv.addObject("emp", emp);
		}
		return mv;
	}
}