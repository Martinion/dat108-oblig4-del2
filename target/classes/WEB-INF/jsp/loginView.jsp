<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Logg inn</title>
	<link rel="stylesheet" href="simple.css">
	
</head>
<body>
	<h2>Logg inn</h2>
    <p style="color: red;">${error}</p>
	<fieldset>
	    <form action="login" method="post">
	        <label for="brukernavn">Brukernavn:</label>
	        <input type="text" id="brukernavn" name="brukernavn" required
			title="Mobilnummeret du registrerte deg med"><br><br>
	
	        <label for="passord">Passord:</label>
	        <input type="password" id="passord" name="passord" required><br><br>
	
	        <button type="submit">Log inn</button>
	    </form>
	</fieldset>
</body>
</html>