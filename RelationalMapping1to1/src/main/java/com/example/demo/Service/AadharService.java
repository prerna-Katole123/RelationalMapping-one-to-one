package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.AadharDto;
import com.example.demo.Entity.Aadhar;
import com.example.demo.Entity.Person;
import com.example.demo.Repo.AadharRepo;
import com.example.demo.Repo.PersonRepo;

@Service
public class AadharService {
	@Autowired
	AadharRepo ar;
	
	@Autowired
	PersonRepo pr;
	
	public void saveAadhar(AadharDto aadharDto)
	{
		Aadhar a=new Aadhar();
		a.setAadharId(aadharDto.getAadharId());
		a.setAadharNo(aadharDto.getAadharNo());
		
		Person p=pr.findById(aadharDto.getPersonId()).get();
		p.setAadhar(a);
		pr.save(p);
		
	}

}
