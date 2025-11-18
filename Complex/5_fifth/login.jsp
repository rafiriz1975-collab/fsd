<%@ page import="java.sql.*" %>
<%
 String username = request.getParameter("username");
 String password = request.getParameter("password");
 Connection conn = null;
 PreparedStatement stmt = null;
 ResultSet rs = null;
 try {
   Class.forName("com.mysql.cj.jdbc.Driver");
   conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/UserDB", "root", ""); // change password if needed
   String query = "SELECT * FROM users WHERE username=? AND password=?";
   stmt = conn.prepareStatement(query);
   stmt.setString(1, username);
   stmt.setString(2, password);
   rs = stmt.executeQuery();
   if (rs.next()) {
     out.println("<h3>Login Successful!</h3>");
   } else {
     out.println("<h3>Invalid Username or Password</h3>");
     out.println("<a href='login.html'>Try Again</a>");
   }
 } catch (Exception e) {
   out.println("<h3>Error: " + e.getMessage() + "</h3>");
 } finally {
   if (rs != null) try { rs.close(); } catch(Exception ignore) {}
   if (stmt != null) try { stmt.close(); } catch(Exception ignore) {}
   if (conn != null) try { conn.close(); } catch(Exception ignore) {}
 }
%>
