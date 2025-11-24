package matheus.zenere.sistemadecadastrodecurriculos.config;

import matheus.zenere.sistemadecadastrodecurriculos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if it doesn't exist
        try {
            userService.findByUsername("admin");
        } catch (Exception e) {
            userService.createAdmin("admin", "admin123", "admin@example.com", "Administrator");
            System.out.println("Default admin created: username=admin, password=admin123");
        }
    }
}

