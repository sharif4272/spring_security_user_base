package SpringSecurity.JWT_authentication.controller;

import SpringSecurity.JWT_authentication.dto.UserInfoDTO;
import SpringSecurity.JWT_authentication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    // Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Registration Page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new UserInfoDTO());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") UserInfoDTO userDto) {
        if (userService.existsByEmail(userDto.getEmail())) {
            return "redirect:/register?error";
        }
        userService.save(userDto);
        return "redirect:/login?success";
    }

    // After login success
    @GetMapping("/home")
    public String homePage() {
        return "home";
    }
}
