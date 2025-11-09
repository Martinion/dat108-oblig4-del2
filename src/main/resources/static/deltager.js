class DeltagerManager {
    
	
    constructor(root) {
		document.querySelector('button[type="submit"]').addEventListener('click', (event) => this.input(event));
		fetch('../api/deltagere').then(response => response.json()).then(deltagere => this.settInn(deltagere)).catch(error => console.log(error));
    }
	
	settInn(deltagere){
		this.deltagere = deltagere;
	}
	
	async input(event) {
			
		const fornavnIn = document.getElementById('fornavn');
		const etternavnIn = document.getElementById('etternavn');
		const mobilIn = document.getElementById('mobil');
		const passordIn = document.getElementById('passord');
		const passordBekreftIn = document.getElementById('passordBekreft');
		fornavnIn.setCustomValidity("");
		etternavnIn.setCustomValidity("");
		mobilIn.setCustomValidity("");
		passordIn.setCustomValidity("");
		passordBekreftIn.setCustomValidity("");
		
		if(fornavnIn.value.trim().length < 2 || fornavnIn.value.trim().length > 20){
			fornavnIn.focus();
			fornavnIn.setCustomValidity("Fornavn må vere minst 2 opp til maks 20 bokstaver");
			fornavnIn.reportValidity();
			event.preventDefault();
			return;
		}
		
		if(!fornavnIn.checkValidity()){
			fornavnIn.focus();
			fornavnIn.reportValidity();
			event.preventDefault();
			return;
		}
		
		if(etternavnIn.value.trim().length < 2 || etternavnIn.value.trim().length > 20){
			etternavnIn.focus();
			etternavnIn.setCustomValidity("Etternavn må vere minst 2 opp til maks 20 bokstaver");
			etternavnIn.reportValidity();
			event.preventDefault();
			return;
		}
		
		if(!etternavnIn.checkValidity()){
			etternavnIn.focus();
			etternavnIn.reportValidity();
			event.preventDefault();
			return;
		}
		
		if(passordIn.value.trim() != passordBekreftIn.value.trim()){
			passordBekreftIn.focus();
			passordBekreftIn.setCustomValidity("Passord må vere like");
			passordBekreftIn.reportValidity();
			event.preventDefault();
			return
		}
		
		if(!mobilIn.checkValidity()){
			mobilIn.focus();
			mobilIn.reportValidity();
			event.preventDefault();
			return;
		}
		
		const mobilNr = mobilIn.value.trim();		
		if(!this.deltagere.every(d => d.mobil != mobilNr)){
			mobilIn.focus();
			mobilIn.setCustomValidity(`Mobilnummer ${mobilIn.value.trim()} er allerede i bruk`);
			mobilIn.reportValidity();
			event.preventDefault();
			return;
		}
	}
}

const rootelement = document.getElementById("root");
new DeltagerManager(rootelement);