<%-- 
    Document   : index
    Created on : Aug 12, 2026, 9:47:47 PM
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
        <form action="MainController" method="post">
        Number 1:    <input type="text" name="Number1" value="" />  <br>
        Number 2:    <input type="text" name="Number2" value="" />  <br>
        Operator:    <input type="text" name="Operator" value="" /> <br>
                     <input type="submit" value="Send" />
            
            ${requestScope.Error}
        </form>
    </body>
</html>
