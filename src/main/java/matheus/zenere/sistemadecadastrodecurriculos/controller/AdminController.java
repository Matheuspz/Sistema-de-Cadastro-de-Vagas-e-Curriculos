package matheus.zenere.sistemadecadastrodecurriculos.controller;

import matheus.zenere.sistemadecadastrodecurriculos.model.Application;
import matheus.zenere.sistemadecadastrodecurriculos.model.ApplicationStatus;
import matheus.zenere.sistemadecadastrodecurriculos.model.JobVacancy;
import matheus.zenere.sistemadecadastrodecurriculos.model.User;
import matheus.zenere.sistemadecadastrodecurriculos.service.ApplicationService;
import matheus.zenere.sistemadecadastrodecurriculos.service.JobVacancyService;
import matheus.zenere.sistemadecadastrodecurriculos.service.ResumeService;
import matheus.zenere.sistemadecadastrodecurriculos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private JobVacancyService jobVacancyService;
    
    @Autowired
    private ApplicationService applicationService;
    
    @Autowired
    private ResumeService resumeService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User admin = userService.findByUsername(authentication.getName());
        List<JobVacancy> vacancies = jobVacancyService.getVacanciesByAdmin(admin.getId());
        model.addAttribute("vacancies", vacancies);
        return "admin/dashboard";
    }
    
    @GetMapping("/vacancies/new")
    public String showCreateVacancyForm() {
        return "admin/create-vacancy";
    }
    
    @PostMapping("/vacancies")
    public String createVacancy(@RequestParam String title,
                                @RequestParam String description,
                                @RequestParam String company,
                                @RequestParam String location,
                                @RequestParam String requirements,
                                Authentication authentication) {
        User admin = userService.findByUsername(authentication.getName());
        JobVacancy vacancy = new JobVacancy();
        vacancy.setTitle(title);
        vacancy.setDescription(description);
        vacancy.setCompany(company);
        vacancy.setLocation(location);
        vacancy.setRequirements(requirements);
        jobVacancyService.createVacancy(vacancy, admin);
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/vacancies/{id}/edit")
    public String showEditVacancyForm(@PathVariable Long id, Model model) {
        JobVacancy vacancy = jobVacancyService.getVacancyById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found"));
        model.addAttribute("vacancy", vacancy);
        return "admin/edit-vacancy";
    }
    
    @PostMapping("/vacancies/{id}")
    public String updateVacancy(@PathVariable Long id,
                               @RequestParam String title,
                               @RequestParam String description,
                               @RequestParam String company,
                               @RequestParam String location,
                               @RequestParam String requirements,
                               @RequestParam(required = false) Boolean active) {
        JobVacancy vacancy = jobVacancyService.getVacancyById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found"));
        vacancy.setTitle(title);
        vacancy.setDescription(description);
        vacancy.setCompany(company);
        vacancy.setLocation(location);
        vacancy.setRequirements(requirements);
        if (active != null) {
            vacancy.setActive(active);
        }
        jobVacancyService.updateVacancy(vacancy);
        return "redirect:/admin/dashboard";
    }
    
    @PostMapping("/vacancies/{id}/delete")
    public String deleteVacancy(@PathVariable Long id) {
        jobVacancyService.deleteVacancy(id);
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/vacancies/{id}/applications")
    public String viewApplications(@PathVariable Long id, Model model) {
        JobVacancy vacancy = jobVacancyService.getVacancyById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found"));
        List<Application> applications = applicationService.getApplicationsByVacancy(id);
        model.addAttribute("vacancy", vacancy);
        model.addAttribute("applications", applications);
        return "admin/view-applications";
    }
    
    @GetMapping("/applications/{id}/resume")
    public ResponseEntity<Resource> downloadResume(@PathVariable Long id) {
        try {
            Application application = applicationService.getApplicationById(id)
                    .orElseThrow(() -> new RuntimeException("Application not found"));
            
            var resumeOpt = resumeService.getResumeByUserId(application.getUser().getId());
            if (resumeOpt.isEmpty()) {
                throw new RuntimeException("Resume not found");
            }
            
            Path filePath = Paths.get(resumeOpt.get().getFilePath());
            Resource resource = new UrlResource(filePath.toUri());
            
            if (resource.exists() && resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, 
                                "attachment; filename=\"" + resumeOpt.get().getFileName() + "\"")
                        .body(resource);
            } else {
                throw new RuntimeException("File not found or not readable");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error downloading file: " + e.getMessage());
        }
    }
    
    @PostMapping("/applications/{id}/status")
    public String updateApplicationStatus(@PathVariable Long id,
                                         @RequestParam ApplicationStatus status) {
        applicationService.updateApplicationStatus(id, status);
        Application application = applicationService.getApplicationById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        return "redirect:/admin/vacancies/" + application.getJobVacancy().getId() + "/applications";
    }
}

