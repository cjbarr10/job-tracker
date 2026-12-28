package com.cjbarr.jobtracker.controller;

import com.cjbarr.jobtracker.entity.JobApplication;
import com.cjbarr.jobtracker.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    @Value("${statuses}")
    private List<String> statuses;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // Trims spaces and turns empty text into null, so @NotNull catches blank fields.
    @InitBinder
    public void initBinder(WebDataBinder dataBinder) {
        StringTrimmerEditor trimmer = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class, trimmer);
    }

    // Principal is the logged-in user. Spring Security passes it in.
    @GetMapping("/list")
    public String list(Model model, Principal principal) {
        model.addAttribute("jobApplications", service.findAll(principal.getName()));
        return "applications/list";
    }

    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model) {
        JobApplication jobApplication = new JobApplication();
        jobApplication.setStatus("Applied");
        jobApplication.setDateApplied(LocalDate.now().toString());

        model.addAttribute("jobApplication", jobApplication);
        model.addAttribute("statuses", statuses);
        return "applications/form";
    }

    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("applicationId") int id, Model model, Principal principal) {
        model.addAttribute("jobApplication", service.findById(id, principal.getName()));
        model.addAttribute("statuses", statuses);
        return "applications/form";
    }

    // BindingResult has to come right after the @Valid object.
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("jobApplication") JobApplication jobApplication,
                       BindingResult bindingResult, Model model, Principal principal) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", statuses);
            return "applications/form";
        }
        service.save(jobApplication, principal.getName());

        // Redirect so that refreshing the page doesn't submit the form twice.
        return "redirect:/applications/list";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam("applicationId") int id, Principal principal) {
        service.deleteById(id, principal.getName());
        return "redirect:/applications/list";
    }
}
