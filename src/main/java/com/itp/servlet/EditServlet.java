package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editurl")
public class EditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String query =
        "UPDATE books SET bookname=?, bookedition=?, bookprice=? WHERE id=?";

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        int id = Integer.parseInt(req.getParameter("id"));
        String bookname = req.getParameter("bname");
        String bookedition = req.getParameter("bedition");
        float bookprice = Float.parseFloat(req.getParameter("bprice"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/db2", "root", "root");
                 PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, bookname);
                ps.setString(2, bookedition);
                ps.setFloat(3, bookprice);
                ps.setInt(4, id);

                int count = ps.executeUpdate();

                if (count == 1)
                    pw.println("<h2>Record Updated Successfully</h2>");
                else
                    pw.println("<h2>No Record Found</h2>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h2>Error Occurred</h2>");
        }

        pw.println("<br><a href='home.html'>HOME</a>");
        pw.println("<a href='booklist'>BOOKLIST</a>");
    }
}
