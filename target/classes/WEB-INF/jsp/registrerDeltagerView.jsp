<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registrer Deltager</title>
	<script defer src="deltager.js"></script>
	<link rel="stylesheet" href="simple.css">
	
</head>
<body>
    <h2>Registrer som Deltager</h2>
	<fieldset>
	    <form action="registrer" method="post">
	        <label for="fornavn">Fornavn:</label>
	        <input type="text" id="fornavn" name="fornavn" required 			
			pattern="^\p{Lu}\p{L}+((\s+\p{Lu}\p{L}+)|(-\p{Lu}\p{L}+))*$"
			title="Tillate tegn er kun bokstaver, mellomrom og enkel bindestrek mellom delnavn"><br><br>
	
	        <label for="etternavn">Etternavn:</label>
	        <input type="text" id="etternavn" name="etternavn" required
			pattern="^\p{Lu}\p{L}*((-\p{Lu}\p{L}+))*$"
			title="Må starte med stor bokstav og kan ikkje inneholde mellomrom"><br><br>
	
	        <label for="mobil">Mobil:</label>
	        <input type="text" id="mobil" name="mobil" required
			pattern="\d{8}"
			title="Mobilnummer må vere 8 siffer"><br><br>
			
			<fieldset>
				<label>Kjønn:</label>
				<label for="mann">Mann</label><br>
				<input type="radio" id="mann" name="kjonn" value="m" required>
			
				<label for="kvinne">Kvinne</label><br>
				<input type="radio" id="kvinne" name="kjonn" value="f" required>
			</fieldset>
	        <label for="passord">Passord:</label>
	        <input type="password" id="passord" name="passord" required
			minlength="6"
			title="Passord må vere minst 6 tegn langt"><br><br>
	
	        <label for="passordBekreft">Bekreft Passord:</label>
	        <input type="password" id="passordBekreft" name="passordBekreft" required><br><br>
	
	        <button type="submit">Registrer</button>
	    </form>
	</fieldset>
</body>
</html>