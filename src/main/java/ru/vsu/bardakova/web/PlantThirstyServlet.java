package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/plants/thirsty")
public class PlantThirstyServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        setUtf8(response);
        request.setAttribute("plants", service.findNeedingWater());
        request.getRequestDispatcher("/WEB-INF/views/thirsty.jsp").forward(request, response);
    }
}