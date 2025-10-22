package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Servlet2 extends HttpServlet{
   
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//super.service(req, resp);
		//String name = req.getParameter("name");
		HttpSession session = req.getSession(false);
		String name = (String)session.getAttribute("name");
		PrintWriter out = resp.getWriter();
		out.println("Hi,"+name+"Attempts completed contact to admin");
	}
}
