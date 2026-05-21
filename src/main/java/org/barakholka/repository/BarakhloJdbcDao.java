package org.barakholka.repository;

import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("jdbc")
public class BarakhloJdbcDao implements BarakhloDao {

    private final DataSource dataSource;
    private final BarakhloRowMapper rowMapper = new BarakhloRowMapper();

    public BarakhloJdbcDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Barakhlo> findAll() {
        String sql = "SELECT * FROM barakhlo";
        List<Barakhlo> result = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int rowNum = 0;
            while (rs.next()) {
                result.add(rowMapper.mapRow(rs, rowNum++));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all barakhlo", e);
        }
        return result;
    }

    @Override
    public List<Barakhlo> findByCategory(BarakhloCategory category) {
        String sql = "SELECT * FROM barakhlo WHERE category = ?";
        List<Barakhlo> result = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, category.name()); // передаём параметр — защита от SQL injection
            try (ResultSet rs = ps.executeQuery()) {
                int rowNum = 0;
                while (rs.next()) {
                    result.add(rowMapper.mapRow(rs, rowNum++));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching barakhlo by category", e);
        }
        return result;
    }

    @Override
    public Barakhlo findById(Long id) {
        String sql = "SELECT * FROM barakhlo WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rowMapper.mapRow(rs, 0);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching barakhlo by id", e);
        }
        return null;
    }

    @Override
    public void save(Barakhlo item) {
        String sql = "INSERT INTO barakhlo (name, category, state, description, price) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, item.getName());
            ps.setString(2, item.getCategory() != null ? item.getCategory().name() : null);
            ps.setString(3, item.getState() != null ? item.getState().name() : null);
            ps.setString(4, item.getDescription());
            ps.setDouble(5, item.getPrice());
            ps.executeUpdate();

            // Получаем сгенерированный базой данных id и ставим его в объект
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    item.setId(keys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error saving barakhlo", e);
        }
    }

    @Override
    public boolean update(Long id, Barakhlo updated) {
        String sql = "UPDATE barakhlo SET name=?, category=?, state=?, description=?, price=? WHERE id=?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, updated.getName());
            ps.setString(2, updated.getCategory() != null ? updated.getCategory().name() : null);
            ps.setString(3, updated.getState() != null ? updated.getState().name() : null);
            ps.setString(4, updated.getDescription());
            ps.setDouble(5, updated.getPrice());
            ps.setLong(6, id);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating barakhlo", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM barakhlo WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting barakhlo", e);
        }
    }
}
