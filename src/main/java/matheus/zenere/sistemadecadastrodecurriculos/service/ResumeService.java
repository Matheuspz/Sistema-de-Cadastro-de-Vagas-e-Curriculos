package matheus.zenere.sistemadecadastrodecurriculos.service;

import matheus.zenere.sistemadecadastrodecurriculos.model.Resume;
import matheus.zenere.sistemadecadastrodecurriculos.model.User;
import matheus.zenere.sistemadecadastrodecurriculos.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class ResumeService {
    
    @Autowired
    private ResumeRepository resumeRepository;
    
    @Autowired
    private FileStorageService fileStorageService;
    
    public Optional<Resume> getResumeByUserId(Long userId) {
        return resumeRepository.findByUser_Id(userId);
    }
    
    public Resume uploadResume(MultipartFile file, User user) throws IOException {
        String filePath = fileStorageService.storeFile(file, user.getId());
        
        // Delete old resume if exists
        Optional<Resume> existingResume = resumeRepository.findByUser_Id(user.getId());
        if (existingResume.isPresent()) {
            fileStorageService.deleteFile(existingResume.get().getFilePath());
            resumeRepository.delete(existingResume.get());
        }
        
        Resume resume = new Resume(
                file.getOriginalFilename(),
                filePath,
                file.getSize(),
                user
        );
        
        return resumeRepository.save(resume);
    }
    
    public void deleteResume(Long resumeId) throws IOException {
        Optional<Resume> resume = resumeRepository.findById(resumeId);
        if (resume.isPresent()) {
            fileStorageService.deleteFile(resume.get().getFilePath());
            resumeRepository.delete(resume.get());
        }
    }
    
    public Resume getResumeById(Long id) {
        return resumeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resume not found with id: " + id));
    }
}

