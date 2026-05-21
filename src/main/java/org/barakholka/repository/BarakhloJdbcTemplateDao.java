package org.barakholka.repository;

import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;


@Repository
@Profile("jdbctemplate")
public class BarakhloJdbcTemplateDao implements BarakhloDao {

    private final JdbcTemplate jdbcTemplate;
    private final BarakhloRowMapper rowMapper = new BarakhloRowMapper();

    public BarakhloJdbcTemplateDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Barakhlo> findAll() {
        String sql = "SELECT * FROM barakhlo";

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public List<Barakhlo> findByCategory(BarakhloCategory category) {
        String sql = "SELECT * FROM barakhlo WHERE category = ?";
        return jdbcTemplate.query(sql, rowMapper, category.name());
    }

    @Override
    public Barakhlo findById(Long id) {
        String sql = "SELECT * FROM barakhlo WHERE id = ?";

        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, id);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Barakhlo item) {
        String sql = "INSERT INTO barakhlo (name, category, state, description, price) VALUES (?, ?, ?, ?, ?)";


        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getName());
            ps.setString(2, item.getCategory() != null ? item.getCategory().name() : null);
            ps.setString(3, item.getState() != null ? item.getState().name() : null);
            ps.setString(4, item.getDescription());
            ps.setDouble(5, item.getPrice());
            return ps;
        }, keyHolder);


        Number key = keyHolder.getKey();
        if (key != null) {
            item.setId(key.longValue());
        }
    }

    @Override
    public boolean update(Long id, Barakhlo updated) {
        String sql = "UPDATE barakhlo SET name=?, category=?, state=?, description=?, price=? WHERE id=?";

        int rowsAffected = jdbcTemplate.update(sql,
                updated.getName(),
                updated.getCategory() != null ? updated.getCategory().name() : null,
                updated.getState() != null ? updated.getState().name() : null,
                updated.getDescription(),
                updated.getPrice(),
                id);

        return rowsAffected > 0;
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM barakhlo WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);
        return rowsAffected > 0;
    }
}
