package com.vcube.sbthapp01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vcube.sbthapp01.repo.LaptopRepo;

@Controller
public class LaptopController {

	//field injection
	//for creating object
	@Autowired
	LaptopRepo laptopRepo;

	@GetMapping("/")
	String getLaptopInfo(Model model) {
		model.addAttribute("allLaptopInfo", laptopRepo.findAll());
		
		return "index";
	}

}
