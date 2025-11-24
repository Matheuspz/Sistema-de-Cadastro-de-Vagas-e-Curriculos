package matheus.zenere.sistemadecadastrodecurriculos.repository;

import matheus.zenere.sistemadecadastrodecurriculos.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {
    Optional<Resume> findByUser_Id(Long userId);
}

