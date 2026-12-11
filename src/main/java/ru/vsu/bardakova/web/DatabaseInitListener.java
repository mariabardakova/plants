package ru.vsu.bardakova.web;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.vsu.bardakova.config.DatabaseMigrator;

@WebListener
public class DatabaseInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        DatabaseMigrator.migrate();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {

    }
}
