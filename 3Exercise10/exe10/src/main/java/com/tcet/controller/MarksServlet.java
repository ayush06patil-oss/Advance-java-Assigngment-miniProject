
package com.tcet.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.tcet.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/marks")
public class MarksServlet extends HttpServlet {

    private ArrayList<Student> students = new ArrayList<>();

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            String roll = request.getParameter("roll");
            students.removeIf(s -> s.getRoll().equals(roll));
        }

        if ("edit".equals(action)) {

    String roll = request.getParameter("roll");

    for (Student s : students) {

        if (s.getRoll().equals(roll)) {

            request.setAttribute("student", s);

            request.getRequestDispatcher("edit.jsp")
                   .forward(request, response);

            return;
        }
    }
}
        request.setAttribute("students", students);
        request.getRequestDispatcher("resultMarks.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {

            Student s = new Student(
                request.getParameter("name"),
                request.getParameter("roll"),
                Integer.parseInt(request.getParameter("m1")),
                Integer.parseInt(request.getParameter("m2")),
                Integer.parseInt(request.getParameter("m3"))
            );

            students.add(s);

        } else if ("update".equals(action)) {

            String roll = request.getParameter("roll");

            for (Student s : students) {
                if (s.getRoll().equals(roll)) {
                    s.updateMarks(
                        Integer.parseInt(request.getParameter("m1")),
                        Integer.parseInt(request.getParameter("m2")),
                        Integer.parseInt(request.getParameter("m3"))
                    );
                    break;
                }
            }
        }

        response.sendRedirect("marks?action=list");
    }
}
