package ma.xproce.videoservice.web;

import ma.xproce.videoservice.dao.entities.AcademicYear;
import ma.xproce.videoservice.security.CustomUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        // Ajouter toutes les années disponibles au modèle
        model.addAttribute("years", AcademicYear.values());
        return "year-selection"; // Template: year-selection.html
    }

    @GetMapping("/years")
    public String yearSelection(Model model) {
        model.addAttribute("years", AcademicYear.values());
        return "year-selection";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUser) {
            CustomUser user = (CustomUser) auth.getPrincipal();
            String role = user.getRole();
            
            if ("PROFESSOR".equals(role)) {
                return "redirect:/years";
            } else if ("STUDENT".equals(role)) {
                return "redirect:/students/" + user.getId() + "/my-stages";
            }
        }
        
        return "redirect:/login";
    }
}

