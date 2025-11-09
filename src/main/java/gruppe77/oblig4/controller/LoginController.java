package gruppe77.oblig4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import gruppe77.oblig4.util.LoginUtil;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LoginController {
	
	@Autowired
	private LoginUtil loginUtil;

    @GetMapping("/login")
    public String login(Model model) {
        return "loginView"; 
    }

    @PostMapping("/login")
    public String loginValidering(
            @RequestParam String brukernavn,
            @RequestParam String passord,
            HttpServletRequest request,
            Model model) {
    	
        if(loginUtil.loggInnBruker(request, brukernavn, passord)) {
        	return "redirect:/deltagerliste"; 
        } else {
        	model.addAttribute("error", "Passord eller brukernavn er feil.");
        	return "loginView";
        }

        
    }
}
