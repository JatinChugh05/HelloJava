<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP WEB APP</title>
</head>
<body>

<h1>JSP Web App to generate the dynamic responses</h1>

<!-- Directive Tag
     -> Used when we want to import any of the jdk packages we want -->
     
     <%@ page import = "java.util.Date"
     
     
      %>


<!-- Declaration Tag -->
<!-- Purpose:
• Used to declare variables and methods.
• The declared variables become instance variables of the generated Servlet.
• The declared methods become methods of the generated Servlet. -->

<%!
  
  int age = 18;

%>


<!-- Scriplet  Tag-->
<!-- Whatever we write in this tag will be considered as to be the body of the service method in the  generated servlet -->
<!-- and also we don't have to declare the objects see,we are not declaring request request object anywhere,but we have to use 'out' for PrintWriter object -->
<!-- • Used to write Java statements.
     • Can contain loops, conditions, variable declarations, etc. -->

<%



String name = request.getParameter("uname");
String ucity = request.getParameter("ucity");
		
		Date date = new Date();

out.println("Hello " + name);  
out.println(" I know you're from " + ucity);

%>


<!-- Expression Tag 
   -> Can be used when we don't want to print value by ourselves-->
   
   <h1><%= date %> </h1>
   <h2><%= ucity %> </h2>


</body>
</html>


