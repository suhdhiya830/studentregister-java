<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<form action="listdata">
<table border="2">
<tr><th>Student Id</th><th>Student Name</th><th>Student Age</th><th>Phone Number</th><th>emailId</th></tr>
<c:forEach items="${i}" var="st">
<tr>
<td>${st.studentId}</td>
<td>${st.studentName }</td>
<td>${st.studentCourse}</td>
<td>${st.age }</td>
<td>${st.phoneNumber }</td>
<td>${st.emailId}</td>
</tr>
</c:forEach>
</table>

</form>
</body>
</html>