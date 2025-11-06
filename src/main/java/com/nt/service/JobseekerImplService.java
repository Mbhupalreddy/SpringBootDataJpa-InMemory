package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.JobSeeker;
import com.nt.repository.IJSRepository;
@Service
public class JobseekerImplService implements IJobseekerService {
	@Autowired
	private IJSRepository jsrepo;
	
	@Override
	public String registerAllJobseekers(List<JobSeeker> list) {
		List<JobSeeker> all = jsrepo.saveAll(list);
		return list.size()+  "the jobseekers record are saved!!  "+all;
	}

}
