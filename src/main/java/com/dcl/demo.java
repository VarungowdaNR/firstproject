package com.dcl;

import java.io.IOException;
import java.io.PrintWriter;


import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/demo")
public class demo  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
//		collecting the ui or form data 
		String name =req.getParameter("username");
		String place=req.getParameter("place");
		
//		PrintWriter out=resp.getWriter();
//		out.println("<h1>hey "+name+" are you from "+place+"");
//		
		resp.getWriter().println("<h1>hey "+name+" are you from "+place+"");
	}

	  
	
}