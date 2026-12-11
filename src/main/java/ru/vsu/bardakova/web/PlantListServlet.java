package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/plants")
public class PlantListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        setUtf8(response);
        request.setAttribute("plants", service.getAllPlants());
        request.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(request, response);
    }
}
