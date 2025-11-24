package matheus.zenere.sistemadecadastrodecurriculos.service;

import matheus.zenere.sistemadecadastrodecurriculos.model.Application;
import matheus.zenere.sistemadecadastrodecurriculos.model.ApplicationStatus;
import matheus.zenere.sistemadecadastrodecurriculos.model.JobVacancy;
import matheus.zenere.sistemadecadastrodecurriculos.model.User;
import matheus.zenere.sistemadecadastrodecurriculos.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private ResumeService resumeService;
    
    public List<Application> getApplicationsByUser(Long userId) {
        return applicationRepository.findByUser_IdOrderByAppliedAtDesc(userId);
    }
    
    public List<Application> getApplicationsByVacancy(Long vacancyId) {
        return applicationRepository.findByJobVacancy_IdOrderByAppliedAtDesc(vacancyId);
    }
    
    public Application applyForVacancy(User user, JobVacancy vacancy, String coverLetter) {
        // Check if user has a resume
        if (resumeService.getResumeByUserId(user.getId()).isEmpty()) {
            throw new RuntimeException("Você deve enviar um currículo antes de se candidatar");
        }
        
        // Check if already applied
        Optional<Application> existing = applicationRepository.findByUser_IdAndJobVacancy_Id(
                user.getId(), vacancy.getId());
        if (existing.isPresent()) {
            throw new RuntimeException("Você já se candidatou para esta vaga");
        }
        
        Application application = new Application();
        application.setUser(user);
        application.setJobVacancy(vacancy);
        application.setCoverLetter(coverLetter);
        
        return applicationRepository.save(application);
    }
    
    public Application updateApplicationStatus(Long applicationId, ApplicationStatus status) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return applicationRepository.save(application);
    }
    
    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }
}

