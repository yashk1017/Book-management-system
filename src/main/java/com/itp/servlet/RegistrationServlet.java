package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns="/register")
public class RegistrationServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
private static final String query="insert into books(bookname,bookedition,bookprice) values(?,?,?)";
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	PrintWriter pw=res.getWriter();
   res.setContentType("text/html");
  String bookname= req.getParameter("bname");
  String bookedition=req.getParameter("bedition");
  float bookprice=Float.parseFloat(req.getParameter("bprice"));
   try {
	Class.forName("com.mysql.cj.jdbc.Driver");
} catch (ClassNotFoundException e) {
	
	e.printStackTrace();
}
   try(Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db2", "root", "root");
	   PreparedStatement ps=con.prepareStatement(query);){
		   ps.setString(1, bookname);
		   ps.setString(2, bookedition);
		   ps.setFloat(3, bookprice);
		  int count= ps.executeUpdate();
		  if(count==1) {
			  pw.println("<h2>Record is registered successfully</h2>");
		  }
		  else {
			  pw.println("<h2>record is not registered</h2>");
		  }
	   }
   catch(SQLException se) {
		   se.printStackTrace();
	   }
    catch (Exception e) {

	e.printStackTrace();
}
   pw.println("<a href='home.html'>HOME</a>");
   pw.println("<br>");
   pw.println("<a href='booklist'>BOOKLIST</a>");
	}
   
	

//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	
//	
//	}

}
