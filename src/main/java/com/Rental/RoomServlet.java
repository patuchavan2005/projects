package com.Rental;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/RoomServlet")
public class RoomServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("customerName");
        String room = request.getParameter("roomNumber");
        String contact = request.getParameter("contact");
        String rent = request.getParameter("rent");

        out.println("<html><body style='font-family:Arial;text-align:center;'>");
        out.println("<h2>Room Rental Details Submitted Successfully!</h2>");
        out.println("<p><b>Customer Name:</b> " + name + "</p>");
        out.println("<p><b>Room Number:</b> " + room + "</p>");
        out.println("<p><b>Contact:</b> " + contact + "</p>");
        out.println("<p><b>Rent Amount:</b> " + rent + "</p>");
        out.println("<br><a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }
}