package com.itp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/editScreen")
public class EditScreenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String query="select bookname,bookedition,bookprice from books where id=?";

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	
		PrintWriter pw=res.getWriter();
		   res.setContentType("text/html");
		  int id=Integer.parseInt(req.getParameter("id"));
		   try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		   try(Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db2", "root", "root");
			   PreparedStatement ps=con.prepareStatement(query);){
			   ps.setInt(1, id);
				  ResultSet rs=ps.executeQuery();
				 
				rs.next();
				   pw.println("<form action='editurl?id="+id+"' method='post' ");	
				      pw.println("<table>");
				   
				      pw.println("<tr>");
				      pw.println("<td> Book Name<td>");
					  pw.println("<td><input type='text' name='bname' value='"+rs.getString(1)  +"'</td>");
					  pw.println("</tr>");
					  
					  pw.println("<tr>");
				      pw.println("<td> Book Edition<td>");
					  pw.println("<td><input type='text' name='bedition' value='"+rs.getString(2)  +"'</td>");
					  pw.println("</tr>");
					  
					  pw.println("<tr>");
				      pw.println("<td> Book Price<td>");
					  pw.println("<td><input type='text' name='bprice' value='"+rs.getString(3)  +"'</td>");
					  pw.println("</tr>");
					
					  pw.println("<tr>");
					  pw.println("<td><input type='submit' value='Edit'></td>");
					  pw.println("<td><input type='reset' value='Cancel'></td>");
					  pw.println("</tr>");
					  
					  pw.println("</table>");
					  pw.println("</form>");
					

					
				  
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
