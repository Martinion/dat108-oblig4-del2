<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" href="simple.css">
</head>
<body>
	<p>Logget inn som ${bruker.mobil} / ${bruker.fornavn} ${bruker.etternavn}</p>
	<table id="deltagertabellen">
		<tr>
			<th align="left">Kjønn</th>
			<th align="left">Fornavn</th>
			<th align="left">Etternavn</th>
			<th>Mobil</th>
		</tr>
		<c:forEach var="d" items="${deltagerliste}">
			<tr class="${d.mobil == bruker.mobil ? 'highlight' : ''}">
				<td align="left">${d.kjonn}</td>
				<td align="left">${d.fornavn}</td>
				<td align="left">${d.etternavn}</td>
				<td>${d.mobil}</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>