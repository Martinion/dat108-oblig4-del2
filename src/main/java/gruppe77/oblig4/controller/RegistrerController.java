package gruppe77.oblig4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import gruppe77.oblig4.Deltager;
import gruppe77.oblig4.service.PassordService;
import gruppe77.oblig4.util.InputValidator;
import gruppe77.oblig4.util.LoginUtil;
import gruppe77.oblig4.util.Password;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class RegistrerController {
	
    private final DeltagerlisteController deltagerlisteController;
    
    @Autowired
    LoginUtil loginUtil;
    
    public RegistrerController(DeltagerlisteController deltagerlisteController) {
    	this.deltagerlisteController = deltagerlisteController;
    }

    @GetMapping("/registrer")
    public String registreringsForm(Model model) {
        return "registrerDeltagerView"; 
    }

    @PostMapping("/registrer")
    public String registrerDeltager(
            @RequestParam String fornavn,
            @RequestParam String etternavn,
            @RequestParam String mobil,
            @RequestParam String kjonn,
            @RequestParam String passord,
            @RequestParam String passordBekreft,
            HttpServletRequest request,
            Model model) {
        
        if (!(InputValidator.fornavnValidator(fornavn) 
        		&& InputValidator.etternavnValidator(etternavn) 
        		&& InputValidator.mobilValidator(mobil) 
        		&& InputValidator.passordValidator(passord, passordBekreft))) {
            return "registrerDeltagerView"; 
        }

        String salt = PassordService.genererTilfeldigSalt();
        
        Deltager deltager = new Deltager(fornavn, etternavn, mobil, new Password(PassordService.hashMedSalt(passord, salt), salt), kjonn);
        model.addAttribute("deltager", deltager);
        deltagerlisteController.addDeltager(deltager);
        
        loginUtil.loggInnBruker(request, mobil, passord);

        return "deltagerRegistrertView"; 
    }
}
