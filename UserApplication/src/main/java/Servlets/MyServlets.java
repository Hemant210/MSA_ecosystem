package Servlets;

import Clients.StockClient;
import entity.Category;
import entity.Stocks;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@WebServlet(name = "MyServlets", urlPatterns = {"/MyServlets"})
public class MyServlets extends HttpServlet {

    @Inject
    @RestClient
    StockClient client;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Collection<Category> categories = client.getAllCategory();

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Stock Management System</h2>");

        out.println("<form method='post'>");

        out.println("Category: <select name='category'>");

        for (Category c : categories) {
            out.println("<option value='" + c.getCatname() + "'>"
                    + c.getCatname() + "</option>");
        }

        out.println("</select><br><br>");

        out.println("From Date: <input type='date' name='fromDate' required><br><br>");

        out.println("To Date: <input type='date' name='toDate' required><br><br>");

        out.println("<input type='submit' value='Submit'>");

        out.println("</form>");

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String category = request.getParameter("category");
        String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");

        Collection<Stocks> stocks
                = client.getStocks(category, fromDate, toDate);

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>Stock Details</h2>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<th>Company</th>");
        out.println("<th>Category</th>");
        out.println("<th>Stock Date</th>");
        out.println("<th>Closing Price</th>");
        out.println("<th>Sensex Closing Value</th>");
        out.println("</tr>");

        for (Stocks s : stocks) {

            out.println("<tr>");

            out.println("<td>" + s.getCompany() + "</td>");

            out.println("<td>" + s.getCatid().getCatname() + "</td>");

            out.println("<td>" + s.getStockdate() + "</td>");

            out.println("<td>" + s.getClosingprice() + "</td>");

            out.println("<td>" + s.getSensexClosingValue() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='MyServlets'>Back</a>");

        out.println("</body></html>");
    }
}
