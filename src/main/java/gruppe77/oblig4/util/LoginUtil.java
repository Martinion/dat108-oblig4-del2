package gruppe77.oblig4.util;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gruppe77.oblig4.Deltager;
import gruppe77.oblig4.DeltagerRepo;
import gruppe77.oblig4.service.PassordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class LoginUtil {
	
	@Autowired
	private DeltagerRepo deltagerRepo;
	
	public void loggUtBruker(HttpSession session) {
		if (session != null) {
			session.invalidate();		
		}
	}

	public boolean loggInnBruker(HttpServletRequest request, String brukernavn, String passord) {

		//NB! 
		loggUtBruker(request.getSession());
		
		Deltager deltager = deltagerRepo.findById(brukernavn).orElse(null);
		
		if(deltager != null) {
			Password dPass = deltager.getPassord();
			if(PassordService.erKorrektPassord(passord, dPass.getSalt(), dPass.getHash())) {
				HttpSession sesjon = request.getSession();
				sesjon.setAttribute("bruker", deltager);
				sesjon.setMaxInactiveInterval(20);
				return true;
			}
		}
		return false;
	}
	
	public boolean erBrukerInnlogget(HttpSession session) {
		return session != null && session.getAttribute("username") != null;
	}

}
