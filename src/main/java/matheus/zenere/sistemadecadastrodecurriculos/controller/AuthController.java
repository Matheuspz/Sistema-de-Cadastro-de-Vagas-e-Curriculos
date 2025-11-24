package matheus.zenere.sistemadecadastrodecurriculos.controller;

import matheus.zenere.sistemadecadastrodecurriculos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }
    
    @GetMapping("/terms")
    public String showTerms() {
        return "terms";
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String email,
                          @RequestParam String fullName,
                          @RequestParam(required = false) Boolean acceptTerms,
                          Model model) {
        try {
            if (acceptTerms == null || !acceptTerms) {
                model.addAttribute("error", "Você deve aceitar os Termos de Uso para se cadastrar.");
                return "register";
            }
            userService.createUser(username, password, email, fullName);
            return "redirect:/login?registered";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}

