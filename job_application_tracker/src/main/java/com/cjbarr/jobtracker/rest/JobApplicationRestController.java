package com.cjbarr.jobtracker.rest;

import com.cjbarr.jobtracker.entity.JobApplication;
import com.cjbarr.jobtracker.service.JobApplicationNotFoundException;
import com.cjbarr.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationRestController {

    private final JobApplicationService service;

    public JobApplicationRestController(JobApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<JobApplication> findAll(Principal principal) {
        return service.findAll(principal.getName());
    }

    @GetMapping("/{applicationId}")
    public JobApplication findById(@PathVariable int applicationId, Principal principal) {
        return service.findById(applicationId, principal.getName());
    }

    @PostMapping
    public JobApplication add(@Valid @RequestBody JobApplication jobApplication, Principal principal) {
        // In case an id was sent in the JSON, force an insert instead of an update.
        jobApplication.setId(0);
        return service.save(jobApplication, principal.getName());
    }

    // The id goes in the JSON body. The service checks that this user owns it.
    @PutMapping
    public JobApplication update(@Valid @RequestBody JobApplication jobApplication, Principal principal) {
        return service.save(jobApplication, principal.getName());
    }

    @DeleteMapping("/{applicationId}")
    public String delete(@PathVariable int applicationId, Principal principal) {
        service.deleteById(applicationId, principal.getName());
        return "Deleted job application id - " + applicationId;
    }

    // These handlers cover this controller only, so the web pages are not affected.
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleException(JobApplicationNotFoundException exc) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Catch-all for anything else, such as a missing company.
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleException(Exception exc) {
        ErrorResponse error = new ErrorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
