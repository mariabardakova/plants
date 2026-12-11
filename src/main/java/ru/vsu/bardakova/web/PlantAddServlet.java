package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.ex.AppException;

import java.io.IOException;

@WebServlet("/plants/new")
public class PlantAddServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        setUtf8(response);
        request.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        setUtf8(response);

        String name = request.getParameter("name");
        String species = request.getParameter("species");
        String intervalStr = request.getParameter("wateringIntervalDays");

        try {
            int interval = Integer.parseInt(intervalStr);
            service.addPlant(name, species, interval);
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