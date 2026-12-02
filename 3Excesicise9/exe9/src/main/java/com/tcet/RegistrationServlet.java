
package com.tcet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String department = request.getParameter("department");
        String email = request.getParameter("email");

        request.setAttribute("name", name);
        request.setAttribute("roll", roll);
        request.setAttribute("department", department);
        request.setAttribute("email", email);

        request.getRequestDispatcher("result.jsp")
               .forward(request, response);
    }
}
