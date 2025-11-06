package com.nt.runners;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.JobSeeker;
import com.nt.service.IJobseekerService;
@Component
public class JobseekersRunners implements CommandLineRunner {
	 @Autowired
	private IJobseekerService service;
	@Override
	public void run(String... args) throws Exception {
		JobSeeker j1=new JobSeeker("jeevan", "mtech", 95.00, 56458125648l, "srikakulam");
		JobSeeker j2=new JobSeeker("ravan", "mtech", 95.00, 56458125648l, "lanka");
		JobSeeker j3=new JobSeeker("indrajith", "civil", 75.00, 56458125648l, "srilanka");
		
		String msg = service.registerAllJobseekers(Arrays.asList(j1,j2,j3));
		System.out.println(msg);

	}

}
