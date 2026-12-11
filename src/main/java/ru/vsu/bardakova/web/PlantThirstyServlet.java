package ru.vsu.bardakova.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.bardakova.entity.Plant;
import ru.vsu.bardakova.repository.impl.JdbcPlantRepository;
import ru.vsu.bardakova.service.PlantService;
import ru.vsu.bardakova.service.impl.PlantServiceImpl;

import java.io.IOException;
import java.util.List;

@WebServlet("/plants/thirsty")
public class PlantThirstyServlet extends HttpServlet {

    private PlantService service;

    @Override
    public void init(){
        service = new PlantServiceImpl(new JdbcPlantRepository());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{

        response.setContentType("text/html; character=UTF-8");
        response.setCharacterEncoding("UTF-8");

        List<Plant> plants = service.findNeedingWater();
        request.setAttribute("plants", plants);
        request.getRequestDispatcher("/WEB-INF/views/thirsty.jsp").forward(request, response);
    }
}
