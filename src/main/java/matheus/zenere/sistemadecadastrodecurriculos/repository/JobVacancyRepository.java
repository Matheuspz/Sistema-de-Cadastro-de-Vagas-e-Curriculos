package matheus.zenere.sistemadecadastrodecurriculos.repository;

import matheus.zenere.sistemadecadastrodecurriculos.model.JobVacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobVacancyRepository extends JpaRepository<JobVacancy, Long> {
    List<JobVacancy> findByActiveTrueOrderByCreatedAtDesc();
    List<JobVacancy> findByCreatedBy_IdOrderByCreatedAtDesc(Long userId);
}

