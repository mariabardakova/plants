package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.entity.Plant;
import ru.vsu.bardakova.ex.AppException;
import ru.vsu.bardakova.repository.impl.JdbcPlantRepository;
import ru.vsu.bardakova.service.PlantService;
import ru.vsu.bardakova.service.impl.PlantServiceImpl;

import java.io.IOException;

@WebServlet("/plants/new")
public class PlantAddServlet extends HttpServlet {

    private PlantService service;

    @Override
    public void init() {
        service = new PlantServiceImpl(new JdbcPlantRepository());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        request.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        String name = request.getParameter("name");
        String species = request.getParameter("species");
        String intervalStr = request.getParameter("wateringIntervalDays");

        try {
            int interval = Integer.parseInt(intervalStr);
            Plant plant = service.addPlant(name, species, interval);
            response.sendRedirect(request.getContextPath() + "/plants");
        } catch (AppException | NumberFormatException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("name", name);
            request.setAttribute("species", species);
            request.setAttribute("wateringIntervalDays", intervalStr);
            request.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(request, response);
        }

    }
}
