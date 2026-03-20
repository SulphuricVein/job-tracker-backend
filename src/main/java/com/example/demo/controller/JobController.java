package com.example.demo.controller;

import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        User user = getCurrentUser();
        return jobService.createJob(job, user);
    }

    @GetMapping
    public List<Job> getMyJobs(@RequestParam(required = false) String status,
                               @RequestParam(required = false) String search) {
        User user = getCurrentUser();
        List<Job> jobs = jobService.getUserJobs(user.getId());

        // Filter by status
        if (status != null && !status.isEmpty() && !status.equals("All")) {
            jobs = jobs.stream()
                    .filter(job -> job.getStatus().equals(status))
                    .collect(Collectors.toList());
        }

        // Search by company or role
        if (search != null && !search.isEmpty()) {
            jobs = jobs.stream()
                    .filter(job ->
                            job.getCompany().toLowerCase().contains(search.toLowerCase()) ||
                                    job.getRole().toLowerCase().contains(search.toLowerCase())
                    )
                    .collect(Collectors.toList());
        }

        return jobs;
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return jobService.updateJob(id, job);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return (User) auth.getPrincipal();
    }
}