<%-- 
    Document   : success
    Created on : Aug 12, 2026, 10:17:09 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    Number 1: ${requestScope.Result.number1} <br>
    Number 2: ${requestScope.Result.number2} <br>
    Result: ${requestScope.Result.result}
    </body>
</html>
