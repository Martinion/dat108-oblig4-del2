<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" href="simple.css">
</head>
<body>
	<h2>Påmeldingsbekreftelse</h2>
	<p>Påmelding er mottat for</p>
	<p>
		<br>${deltager.fornavn}</br>
		<br>${deltager.etternavn}</br>
		<br>${deltager.mobil}</br>
		<br>${deltager.kjonn}</br>
	</p>
	<a href="../deltagerliste">Gå til deltagerliste</a>
</body>
</html>