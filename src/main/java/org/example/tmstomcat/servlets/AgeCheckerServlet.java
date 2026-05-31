package org.example.tmstomcat.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/age-check")
public class AgeCheckerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html; charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        String message = getMessageForAge(Integer.parseInt(req.getParameter("age")));
        resp.getWriter().write(message);
    }

    private String getMessageForAge(int age) {
        if(age >= 18) {
            return "Вы совершеннолетний";
        } else {
            return "Вы несовершеннолетний";
        }
    }
}
