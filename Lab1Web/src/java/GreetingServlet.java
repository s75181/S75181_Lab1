/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/GreetingServlet"})
public class GreetingServlet extends HttpServlet {

    /**
     * Handles the HTTP GET method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get the 'name' parameter from the request. If not present, set it to "Guest"
        String name = request.getParameter("name");
        if (name == null || name.isEmpty()) {
            name = "Guest";  // Default name if parameter is not provided
        }
        
        // Set the 'name' attribute to be accessed in the JSP
        request.setAttribute("name", name);
        
        // Forward the request to the greeting.jsp page
        RequestDispatcher dispatcher = request.getRequestDispatcher("/greeting.jsp");
        dispatcher.forward(request, response);
    }

    // No need to override doPost() unless you need to handle POST requests
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
    
    @Override
    public String getServletInfo() {
        return "GreetingServlet handles the greeting logic and forwards to greeting.jsp.";
    }
}