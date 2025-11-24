package matheus.zenere.sistemadecadastrodecurriculos.service;

import matheus.zenere.sistemadecadastrodecurriculos.model.JobVacancy;
import matheus.zenere.sistemadecadastrodecurriculos.model.User;
import matheus.zenere.sistemadecadastrodecurriculos.repository.JobVacancyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobVacancyService {
    
    @Autowired
    private JobVacancyRepository jobVacancyRepository;
    
    public List<JobVacancy> getAllActiveVacancies() {
        return jobVacancyRepository.findByActiveTrueOrderByCreatedAtDesc();
    }
    
    public List<JobVacancy> getVacanciesByAdmin(Long adminId) {
        return jobVacancyRepository.findByCreatedBy_IdOrderByCreatedAtDesc(adminId);
    }
    
    public Optional<JobVacancy> getVacancyById(Long id) {
        return jobVacancyRepository.findById(id);
    }
    
    public JobVacancy createVacancy(JobVacancy vacancy, User admin) {
        vacancy.setCreatedBy(admin);
        return jobVacancyRepository.save(vacancy);
    }
    
    public JobVacancy updateVacancy(JobVacancy vacancy) {
        return jobVacancyRepository.save(vacancy);
    }
    
    public void deleteVacancy(Long id) {
        jobVacancyRepository.deleteById(id);
    }
}

