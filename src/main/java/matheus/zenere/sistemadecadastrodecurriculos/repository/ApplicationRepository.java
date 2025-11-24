package matheus.zenere.sistemadecadastrodecurriculos.repository;

import matheus.zenere.sistemadecadastrodecurriculos.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByUser_IdOrderByAppliedAtDesc(Long userId);
    List<Application> findByJobVacancy_IdOrderByAppliedAtDesc(Long jobVacancyId);
    Optional<Application> findByUser_IdAndJobVacancy_Id(Long userId, Long jobVacancyId);
}

