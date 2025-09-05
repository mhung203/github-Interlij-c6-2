<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="mhung.chuong6_2.Survey" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Survey Result</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }
        h1 {
            color: teal;
        }
        p {
            margin: 5px 0;
        }
        b {
            display: inline-block;
            width: 120px;
        }
        .btn {
            margin-top: 15px;
        }
    </style>
</head>
<body>
<h1>Thanks for taking our survey!</h1>
<p>Here is the information that you entered:</p>

<%
    Survey survey = (Survey) request.getAttribute("survey");
    if(survey != null) {
%>
<p><b>Email:</b> <%= survey.getEmail() %></p>
<p><b>First Name:</b> <%= survey.getFirstName() %></p>
<p><b>Last Name:</b> <%= survey.getLastName() %></p>
<p><b>Heard From:</b> <%= survey.getHeardFrom() %></p>
<p><b>Updates:</b> <%= survey.getUpdate() %></p>
<p><b>Contact Via:</b> <%= survey.getContact() %></p>
<%
    }
%>
<form action="index.html" method="get">
    <input type="submit" value="Return" class="btn"/>
</form>
</body>
</html>
