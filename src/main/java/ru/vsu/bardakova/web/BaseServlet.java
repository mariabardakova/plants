package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.ex.ValidationException;
import ru.vsu.bardakova.repository.impl.JdbcPlantRepository;
import ru.vsu.bardakova.service.PlantService;
import ru.vsu.bardakova.service.impl.PlantServiceImpl;

import java.io.IOException;
import java.util.UUID;

public abstract class BaseServlet extends HttpServlet {

    protected PlantService service;

    @Override
    public void init(){
        service = new PlantServiceImpl(new JdbcPlantRepository());

    }

    protected void setUtf8(HttpServletResponse response) {
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
    }

    protected UUID parseUuid(String idStr) {
        if (idStr == null || idStr.isBlank()) {
            throw new ValidationException("Не указан id растения");
        }
        try {
            return UUID.fromString(idStr);
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Некорректный id растения");
        }
    }

    protected void forwardWithError(HttpServletRequest request, HttpServletResponse response,
                                    String error, String view) throws ServletException, IOException {
        request.setAttribute("error", error);
        request.setAttribute("plants", service.getAllPlants());
        request.getRequestDispatcher(view).forward(request, response);
    }


}
