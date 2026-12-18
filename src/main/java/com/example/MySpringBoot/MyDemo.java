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

	@RequestMapping("/getemp")
	public ModelAndView getEmp(
			@RequestParam(required = false) String type,
			@RequestParam(required = false) String value,
			@RequestParam(required = false) String end) {
		ModelAndView mv = new ModelAndView("getemp");
		List<Employee> list = null;

		if (type != null) {
			switch (type) {
				case "all":
					list = repo.findAll();
					break;
				case "id":
					if (value != null && value.matches("\\d+")) {
						Employee e = repo.findById(Integer.parseInt(value)).orElse(null);
						list = e == null ? List.of() : List.of(e);
					}
					break;
				case "name":
					if (value != null && !value.trim().isEmpty()) {
						list = repo.findByName(value.trim());
					}
					break;
				case "gt":
					if (value != null && value.matches("\\d+")) {
						list = repo.findByIdGreaterThan(Integer.parseInt(value));
					}
					break;
				case "lt":
					if (value != null && value.matches("\\d+")) {
						list = repo.findByIdLessThan(Integer.parseInt(value));
					}
					break;
				case "between":
					if (value != null && end != null && value.matches("\\d+") && end.matches("\\d+")) {
						list = repo.findByIdBetween(Integer.parseInt(value), Integer.parseInt(end));
					}
					break;
				case "like":
					if (value != null && !value.trim().isEmpty()) {
						list = repo.findByNameContaining(value.trim());
					}
					break;
			}
			mv.addObject("emps", list);
		}
		return mv;
	}
}