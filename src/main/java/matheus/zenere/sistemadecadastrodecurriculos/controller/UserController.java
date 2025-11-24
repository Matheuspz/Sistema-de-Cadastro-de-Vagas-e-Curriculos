package matheus.zenere.sistemadecadastrodecurriculos.controller;

import matheus.zenere.sistemadecadastrodecurriculos.model.Application;
import matheus.zenere.sistemadecadastrodecurriculos.model.JobVacancy;
import matheus.zenere.sistemadecadastrodecurriculos.model.Resume;
import matheus.zenere.sistemadecadastrodecurriculos.model.User;
import matheus.zenere.sistemadecadastrodecurriculos.service.ApplicationService;
import matheus.zenere.sistemadecadastrodecurriculos.service.JobVacancyService;
import matheus.zenere.sistemadecadastrodecurriculos.service.ResumeService;
import matheus.zenere.sistemadecadastrodecurriculos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ResumeService resumeService;
    
    @Autowired
    private JobVacancyService jobVacancyService;
    
    @Autowired
    private ApplicationService applicationService;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Optional<Resume> resume = resumeService.getResumeByUserId(user.getId());
        List<Application> applications = applicationService.getApplicationsByUser(user.getId());
        
        model.addAttribute("user", user);
        model.addAttribute("resume", resume.orElse(null));
        model.addAttribute("applications", applications);
        return "user/dashboard";
    }
    
    @GetMapping("/resume/upload")
    public String showUploadResumeForm() {
        return "user/upload-resume";
    }
    
    @PostMapping("/resume/upload")
    public String uploadResume(@RequestParam("file") MultipartFile file,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(authentication.getName());
            resumeService.uploadResume(file, user);
            redirectAttributes.addFlashAttribute("success", "Currículo enviado com sucesso!");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao enviar currículo: " + e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/user/dashboard";
    }
    
    @GetMapping("/vacancies")
    public String listVacancies(Model model) {
        List<JobVacancy> vacancies = jobVacancyService.getAllActiveVacancies();
        model.addAttribute("vacancies", vacancies);
        return "user/vacancies";
    }
    
    @GetMapping("/vacancies/{id}")
    public String viewVacancy(@PathVariable Long id, Authentication authentication, Model model) {
        JobVacancy vacancy = jobVacancyService.getVacancyById(id)
                .orElseThrow(() -> new RuntimeException("Vacancy not found"));
        
        User user = userService.findByUsername(authentication.getName());
        Optional<Application> existingApplication = applicationService.getApplicationsByUser(user.getId()).stream()
                .filter(app -> app.getJobVacancy().getId().equals(id))
                .findFirst();
        
        model.addAttribute("vacancy", vacancy);
        model.addAttribute("hasApplied", existingApplication.isPresent());
        model.addAttribute("application", existingApplication.orElse(null));
        return "user/vacancy-details";
    }
    
    @PostMapping("/vacancies/{id}/apply")
    public String applyForVacancy(@PathVariable Long id,
                                 @RequestParam(required = false) String coverLetter,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(authentication.getName());
            JobVacancy vacancy = jobVacancyService.getVacancyById(id)
                    .orElseThrow(() -> new RuntimeException("Vacancy not found"));
            
            applicationService.applyForVacancy(user, vacancy, coverLetter);
            redirectAttributes.addFlashAttribute("success", "Candidatura enviada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/user/vacancies/" + id;
    }
}

