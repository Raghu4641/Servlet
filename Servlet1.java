package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Servlet1 extends HttpServlet {
	int count=3;
	//private String String name;
   @Override
protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	//super.service(arg0, arg1);
	   String originalPassword="Raghu";
	   resp.setContentType("text/html");
	   String name = req.getParameter("name");
	   String givenPassword = req.getParameter("password");
	   PrintWriter out = resp.getWriter();
	   HttpSession session = req.getSession();
	   session.setAttribute("name",name);
	   if(givenPassword.equals(originalPassword)) {
		   
		    out.println("Hi,"+name+"Welcome to Home Page");
	   }
	   else if(count >0){
		   out.println("Invlaid Password"+count+"Attempts left");
		   RequestDispatcher rd = req.getRequestDispatcher("index.html");
		   rd.include(req, resp);
		   count--;
		  
	   }
	   else {
		   //out.println("Attempts completed Contact to admin");
		   //RequestDispatcher rd = req.getRequestDispatcher("callingServlet2");
		  // rd.forward(req, resp);
		   resp.sendRedirect("calltoServlet2");
	   }
}
}
