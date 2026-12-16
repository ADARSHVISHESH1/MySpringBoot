package com.example.MySpringBoot;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyDemo {

	@RequestMapping("/mydemo")
	public ModelAndView m1(Student s) {
		ModelAndView mv = new ModelAndView();
		mv.addObject("obj", s);
		mv.setViewName("myfile");
		return mv;
	}
	//http://localhost:8080/mydemo?name=Adarsh&age=22&id=101
}