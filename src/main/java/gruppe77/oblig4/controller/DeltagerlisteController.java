package gruppe77.oblig4.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import gruppe77.oblig4.Deltager;
import gruppe77.oblig4.DeltagerRepo;
import gruppe77.oblig4.Deltagere;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class DeltagerlisteController {
	
	@Autowired 
	private DeltagerRepo deltagerRepo;
	
	@GetMapping("/api/deltagere")
	@ResponseBody 
	public List<Deltager> personer() {
		List<Deltager> deltagere = deltagerRepo.findAll();
		deltagere.sort((d1, d2)->d1.compareTo(d2));
		return deltagere;
	}
	
	@GetMapping("/api/leggTil")
	@ResponseBody 
	public void leggTil() {
		Deltagere.deltagere.forEach(d -> deltagerRepo.save(d));
	}
	
	@GetMapping("/deltagerliste")
	public String personliste(Model model, HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if(session == null) {
			return "redirect:/login";
		}
		model.addAttribute("bruker", session.getAttribute("bruker"));
		model.addAttribute("deltagerliste", personer()); 
		return "deltagerlisteView"; 	
	}
	
    public Deltager addDeltager(@RequestBody Deltager nyDeltager) {  
        return deltagerRepo.save(nyDeltager);
    }
}
