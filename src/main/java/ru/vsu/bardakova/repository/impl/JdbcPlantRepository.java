package ru.vsu.bardakova.repository.impl;

import ru.vsu.bardakova.config.DataSourceProvider;
import ru.vsu.bardakova.entity.Plant;
import ru.vsu.bardakova.ex.RepositoryException;
import ru.vsu.bardakova.repository.PlantRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JdbcPlantRepository implements PlantRepository {

    private static final String SQL_INSERT = "INSERT INTO plants (name, species, last_watered, watering_interval_days, id) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE = "UPDATE plants SET name=?, species=?, last_watered=?, watering_interval_days=? WHERE id=?";

    private static final String SQL_DELETE_BY_ID = "DELETE FROM plants WHERE id = ?";

    private static final String SQL_SELECT_BY_ID = "SELECT * FROM plants WHERE id = ?";

    private static final String SQL_SELECT_ALL = "SELECT * FROM plants ORDER BY name";

    private static final String SQL_SELECT_BY_NAME = "SELECT * FROM plants WHERE LOWER(name) = LOWER(?)";

    private static final String SQL_SELECT_NEEDING_WATER = "SELECT * FROM plants WHERE last_watered IS NULL OR last_watered + watering_interval_days <= ?";

    @Override
    public void save(Plant plant) {
        if (plant == null) throw new RepositoryException("Нельзя сохранить пустое растение");

        boolean exists = findById(plant.getId()).isPresent();

        String sql = exists ? SQL_UPDATE : SQL_INSERT;

        try (Connection conn = DataSourceProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, plant.getName());
            ps.setString(2, plant.getSpecies());

            if (plant.getLastWatered() == null) {
                ps.setNull(3, Types.DATE);
            } else {
                ps.setDate(3, Date.valueOf(plant.getLastWatered()));
            }

            ps.setInt(4, plant.getWateringIntervalDays());
            ps.setObject(5, plant.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка при сохранении растения: " + e.getMessage());
        }
    }

    @Override
    public void delete(Plant plant) {
        if (plant != null) deleteById(plant.getId());
    }

    @Override
    public void deleteById(UUID id) {
        try (Connection conn = DataSourceProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE_BY_ID)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка при удалении растения: " + e.getMessage());
        }
    }

    @Override
    public Optional<Plant> findById(UUID id) {
        try (Connection conn = DataSourceProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRowToPlant(rs));
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка при поиске растения по ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Plant> findAll() {
        return executeQuery(SQL_SELECT_ALL);
    }

    @Override
    public boolean existsById(UUID id) {
        return findById(id).isPresent();
    }

    @Override
    public List<Plant> findByName(String name) {
        return executeQuery(SQL_SELECT_BY_NAME, name);
    }

    @Override
    public List<Plant> findNeedingWater(LocalDate today) {
        return executeQuery(SQL_SELECT_NEEDING_WATER, Date.valueOf(today)
        );
    }

    private Plant mapRowToPlant(ResultSet rs) throws SQLException {
        UUID id = rs.getObject("id", UUID.class);
        String name = rs.getString("name");
        String species = rs.getString("species");

        Date lastWateredSql = rs.getDate("last_watered");
        LocalDate lastWatered = lastWateredSql != null ? lastWateredSql.toLocalDate() : null;

        int interval = rs.getInt("watering_interval_days");

        return new Plant(id, name, species, lastWatered, interval);
    }

    private List<Plant> executeQuery(String sql, Object... params) {
        List<Plant> result = new ArrayList<>();
        try (Connection conn = DataSourceProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRowToPlant(rs));
                }
            }
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка при выполнении запроса: " + e.getMessage());
        }
        return result;
    }
}