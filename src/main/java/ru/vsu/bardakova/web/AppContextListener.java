package ru.vsu.bardakova.web;


import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.vsu.bardakova.config.DatabaseMigrator;
import ru.vsu.bardakova.repository.impl.JdbcPlantRepository;
import ru.vsu.bardakova.service.PlantService;
import ru.vsu.bardakova.service.impl.PlantServiceImpl;

@WebListener
public class AppContextListener implements ServletContextListener {

    public static final String PLANT_SERVICE_ATTR = "plantService";

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        DatabaseMigrator.migrate();
        PlantService service = new PlantServiceImpl(new JdbcPlantRepository());
        sce.getServletContext().setAttribute(PLANT_SERVICE_ATTR, service);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

    }
}
