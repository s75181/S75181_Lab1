<%-- 
    Document   : greeting.jsp
    Created on : 31 Mar 2026, 5:52:09 pm
    Author     : User
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Greeting</title>
    <!-- Meta tag for automatic page refresh every 5 seconds -->
    <meta http-equiv="refresh" content="5">
</head>
<body>
    <!-- Display the greeting message with the name from the servlet -->
    <h1>Hello, <%= request.getAttribute("name") %>!</h1>

    <!-- Display the current date and time -->
    <p>Current Date and Time: <%= new java.util.Date() %></p>
</body>
</html>