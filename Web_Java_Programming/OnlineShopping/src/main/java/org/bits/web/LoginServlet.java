package org.bits.web;

import jakarta.servlet.ServletConfig;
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

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psAuthenticate = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		
		try {
			
			String driver = config.getInitParameter("driverclass");
			String url = config.getInitParameter("url");
			String dbUser = config.getInitParameter("dbUser");
		    String dbPwd =config.getInitParameter("dbPassword");
		    
					Class.forName(driver);

					connection = DriverManager.getConnection(url,dbUser,dbPwd);
			
			
		}catch(ClassNotFoundException|SQLException e){
			e.printStackTrace();
			throw new ServletException("Failed to initialize servlet");
		}
				
	}
       
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ResultSet result = null;
		
		try {
			
			psAuthenticate.clearParameters();
			String userName = request.getParameter("userName") ;
			String password = request.getParameter("password");
			PrintWriter out = response.getWriter();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}
		finally {
			
		}
		
		
		
		
	}
	
	
	@Override
	public void destroy() {
		try {
			if(psAuthenticate != null)
			psAuthenticate.close();
			if(connection != null)
			connection.close();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}


	

}
