package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Person;
import com.example.demo.Repo.PersonRepo;

@Service
public class PersonService {
	@Autowired
	PersonRepo pr;
	
	public void savePersonInfo(Person p)
	{
		pr.save(p);
	}

}
