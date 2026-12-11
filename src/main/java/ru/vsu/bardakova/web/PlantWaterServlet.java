package ru.vsu.bardakova.web;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.ex.AppException;
import ru.vsu.bardakova.repository.impl.JdbcPlantRepository;
import ru.vsu.bardakova.service.PlantService;
import ru.vsu.bardakova.service.impl.PlantServiceImpl;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/plants/water")
public class PlantWaterServlet extends HttpServlet {

    private PlantService service;

    @Override
    public void init() {
        service = new PlantServiceImpl(new JdbcPlantRepository());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idStr = request.getParameter("id");
        try {
            UUID id = UUID.fromString(idStr);
            service.waterPlant(id);
            response.sendRedirect(request.getContextPath() + "/plants");
        } catch (AppException | IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(request, response);
        }
    }
}
