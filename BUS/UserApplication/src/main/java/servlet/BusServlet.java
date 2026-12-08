
package servlet;

import client.BusClient;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.WebApplicationException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import models.Busmaster;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@WebServlet(name = "BusServlet", urlPatterns = {"/BusServlet"})
public class BusServlet extends HttpServlet {

    @Inject
    @RestClient
    private BusClient client;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    private void process(HttpServletRequest req,
                         HttpServletResponse resp) throws IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String source = req.getParameter("source");
        String destination = req.getParameter("destination");

        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Bus Results</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;margin:30px}");
            out.println("table{border-collapse:collapse;width:100%}");
            out.println("th,td{border:1px solid #444;padding:10px}");
            out.println("th{background:#dde}");
            out.println("</style></head><body>");

            out.println("<h2>Buses from " + esc(source)
                    + " to " + esc(destination) + "</h2>");

            if (source == null || source.isBlank()
                    || destination == null || destination.isBlank()) {

                out.println("<p>Please enter source and destination.</p>");

            } else {

                try {

                    String token = client.getToken();

                    Collection<Busmaster> buses =
                            client.getBuses(
                                    token,
                                    source.trim(),
                                    destination.trim()
                            );

                    if (buses == null || buses.isEmpty()) {

                        out.println("<p>No buses found.</p>");

                    } else {

                        out.println("<table>");

                        out.println("<tr>");
                        out.println("<th>Bus ID</th>");
                        out.println("<th>Bus Name</th>");
                        out.println("<th>Bus Type</th>");
                        out.println("<th>Registration No</th>");
                        out.println("<th>Capacity</th>");
                        out.println("<th>Arrival Time</th>");
                        out.println("</tr>");

                        for (Busmaster b : buses) {

                            out.println("<tr>");

                            out.println("<td>" + b.getBusid() + "</td>");

                            out.println("<td>"
                                    + esc(b.getBusname()) + "</td>");

                            out.println("<td>"
                                    + esc(b.getBustype()) + "</td>");

                            out.println("<td>"
                                    + esc(b.getRegistrationno()) + "</td>");

                            out.println("<td>"
                                    + b.getCapacity() + "</td>");

                            out.println("<td>"
                                    + esc(b.getArrivaltime() == null
                                    ? "" : b.getArrivaltime().toString())
                                    + "</td>");

                            out.println("</tr>");
                        }

                        out.println("</table>");
                    }

                } catch (WebApplicationException e) {

                    int status = e.getResponse() != null
                            ? e.getResponse().getStatus() : 0;

                    out.println("<p style='color:red'>");

                    if (status == 401) {
                        out.println("Unauthorized! Invalid or expired JWT token.");
                    } else if (status == 403) {
                        out.println("Forbidden! Your JWT role is not authorized.");
                    } else if (status == 404) {
                        out.println("Bus API not found. Check REST URL.");
                    } else {
                        out.println("Request failed. HTTP " + status);
                    }

                    out.println("</p>");

                    e.printStackTrace();

                } catch (Exception e) {

                    e.printStackTrace();

                    out.println("<p style='color:red'>");
                    out.println("Error: " + esc(e.getMessage()));
                    out.println("</p>");
                }
            }

            out.println("<br><a href='index.html'>Search Again</a>");

            out.println("</body></html>");
        }
    }

    private static String esc(String s) {

        if (s == null) {
            return "";
        }

        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }

    @Override
    public String getServletInfo() {
        return "Bus Search Servlet";
    }
}
