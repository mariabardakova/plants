package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.entity.Plant;

import java.io.IOException;
import java.util.List;

@WebServlet("/plants/search")
public class PlantSearchServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        setUtf8(response);

        String query = request.getParameter("name");
        List<Plant> plants = (query == null || query.isBlank())
                ? List.of()
                : service.findByName(query);

        request.setAttribute("plants", plants);
        request.setAttribute("query", query);
        request.getRequestDispatcher("/WEB-INF/views/search.jsp").forward(request, response);
    }
}