package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/booklist")
public class Booklist extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String query1="select * from books";

 
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		PrintWriter pw=res.getWriter();
	   res.setContentType("text/html");
	  
	   try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	} catch (ClassNotFoundException e) {
		
		e.printStackTrace();
	}
	   try(Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db2", "root", "root");
		   PreparedStatement ps=con.prepareStatement(query1);){
			  ResultSet rs=ps.executeQuery();
			  pw.println("<table border='4'>");
			  pw.println("<tr>");
			  pw.println("<th>book id</th>");
			  pw.println("<th>book name</th>");
			  pw.println("<th>book edition</th>");
			  pw.println("<th>book price</th>");
			  pw.println("<th>Edit</th>");
			  pw.println("<th>Delete</th>");
			  pw.println("</tr>");
			  while(rs.next()) {
				  pw.println("<tr>");
				  pw.println("<td>"+rs.getInt(1)  +"</td>");
				  pw.println("<td>"+rs.getString(2)  +"</td>");
				  pw.println("<td>"+rs.getString(3)  +"</td>");
				  pw.println("<td>"+rs.getFloat(4)  +"</td>");
				  pw.println("<td><a href='editScreen?id="+rs.getInt(1)+"'>edit</a></td>");
				  pw.println("<td><a href='deleteurl?id="+rs.getInt(1)+"'>Delete</a></td>");

				  pw.println("</tr>");
			  }
		   }
	   catch(SQLException se) {
			   se.printStackTrace();
		   }
	    catch (Exception e) {

		e.printStackTrace();
	}
	   pw.println("<a href='home.html'>HOME</a>");

		}
	   
		

}
