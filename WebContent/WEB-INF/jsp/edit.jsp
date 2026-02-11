<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
        <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="edit"><input type="submit" value="Edit">
</form>
<form action="editdata"><br>
Enter Id:<input type="text" name=studentid><br>
<td><a href="<%=request.getContextPath() %>/showEditStudent?studentid=<c:out value='${st.studentId}'/>" >Edit</a></td>
<input type="submit" value="save">
</form><br><br>
${n} ,<br>

</body>
</html>