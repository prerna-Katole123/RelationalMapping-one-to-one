package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.AadharDto;
import com.example.demo.Service.AadharService;

@RestController
public class AadharController {
	@Autowired
	AadharService as;
	
	@PostMapping("aadhar")
	public ResponseEntity<String> addAadhar(@RequestBody AadharDto aadharDto)
	{
		as.saveAadhar(aadharDto);
		return new ResponseEntity<>(HttpStatus.CREATED);
	}

}
