/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Servlets;

import Clients.ExampleClient;
import Enitiy.Busmaster;
import jakarta.inject.Inject;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Collection;
import org.eclipse.microprofile.rest.client.inject.RestClient;

/**
 *
 * @author Rahul
 */
@WebServlet(name = "MyServlets", urlPatterns = {"/MyServlets"})
public class MyServlets extends HttpServlet {

    @Inject
    @RestClient
    ExampleClient ex;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            out.println("<h2>Servlet is working!</h2>");

            Collection<Busmaster> bus = ex.getAllBus();

            out.println("<h3>REST API Response</h3>");

            if (bus == null || bus.isEmpty()) {
                out.println("<p>No buses found.</p>");
                return;
            }

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Bus Name</th>");
            out.println("<th>Bus Type</th>");
            out.println("<th>Registration No</th>");
            out.println("<th>Capacity</th>");
            out.println("<th>Arrival Time</th>");
            out.println("</tr>");

            out.println("<h3>Search Bus</h3>");

            out.println("<form method='post' action='MyServlets'>");

            out.println("Source: <input type='text' name='source' required>");
            out.println("<br><br>");

            out.println("Destination: <input type='text' name='destination' required>");
            out.println("<br><br>");

            out.println("<input type='submit' value='Search Bus'>");

            out.println("</form>");
            for (Busmaster b : bus) {
                out.println("<tr>");
                out.println("<td>" + b.getBusname() + "</td>");
                out.println("<td>" + b.getBustype() + "</td>");
                out.println("<td>" + b.getRegistrationno() + "</td>");
                out.println("<td>" + b.getCapacity() + "</td>");
                out.println("<td>" + b.getArrivaltime() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String source = request.getParameter("source");
        String destination = request.getParameter("destination");

        Collection<Busmaster> bus = ex.getBus(source, destination);

        out.println("<h2>Search Results</h2>");

        if (bus == null || bus.isEmpty()) {
            out.println("<h3>No buses found!</h3>");
            return;
        }

        out.println("<table border='1'>");
        out.println("<tr>");
        out.println("<th>Bus Name</th>");
        out.println("<th>Bus Type</th>");
        out.println("<th>Registration No</th>");
        out.println("<th>Capacity</th>");
        out.println("<th>Arrival Time</th>");
        out.println("</tr>");

        for (Busmaster b : bus) {
            out.println("<tr>");
            out.println("<td>" + b.getBusname() + "</td>");
            out.println("<td>" + b.getBustype() + "</td>");
            out.println("<td>" + b.getRegistrationno() + "</td>");
            out.println("<td>" + b.getCapacity() + "</td>");
            out.println("<td>" + b.getArrivaltime() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
