package com.example.demo.service;

import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job createJob(Job job, User user) {
        job.setUser(user);
        return jobRepository.save(job);
    }

    public List<Job> getUserJobs(Long userId) {
        return jobRepository.findByUserId(userId);
    }

    public Job updateJob(Long jobId, Job updatedJob) {
        Job job = jobRepository.findById(jobId).orElseThrow();
        job.setCompany(updatedJob.getCompany());
        job.setRole(updatedJob.getRole());
        job.setStatus(updatedJob.getStatus());
        job.setAppliedDate(updatedJob.getAppliedDate());
        job.setLink(updatedJob.getLink());
        return jobRepository.save(job);
    }

    public void deleteJob(Long jobId) {
        jobRepository.deleteById(jobId);
    }
}