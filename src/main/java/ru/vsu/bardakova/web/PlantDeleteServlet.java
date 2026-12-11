package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.ex.AppException;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/plants/delete")
public class PlantDeleteServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            UUID id = parseUuid(request.getParameter("id"));
            service.deletePlant(id);
            response.sendRedirect(request.getContextPath() + "/plants");
        } catch (AppException e) {
            forwardWithError(request, response, e.getMessage(), "/WEB-INF/views/list.jsp");
        }
    }
}