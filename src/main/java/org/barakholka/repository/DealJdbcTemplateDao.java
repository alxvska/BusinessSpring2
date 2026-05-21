package org.barakholka.repository;

import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;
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
public class DealJdbcTemplateDao implements DealDao {

    private final JdbcTemplate jdbcTemplate;
    private final DealRowMapper rowMapper = new DealRowMapper();

    public DealJdbcTemplateDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Deal> findAll() {
        return jdbcTemplate.query("SELECT * FROM deal", rowMapper);
    }

    @Override
    public List<Deal> findByStatus(DealStatus status) {
        return jdbcTemplate.query(
                "SELECT * FROM deal WHERE status = ?",
                rowMapper,
                status.name()
        );
    }

    @Override
    public List<Deal> findByItemId(Long itemId) {
        return jdbcTemplate.query(
                "SELECT * FROM deal WHERE item_id = ?",
                rowMapper,
                itemId
        );
    }

    @Override
    public Deal findById(Long id) {
        try {
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM deal WHERE id = ?",
                    rowMapper,
                    id
            );
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public void save(Deal deal) {
        String sql = "INSERT INTO deal (item_id, seller_name, buyer_name, status, agreed_price) " +
                     "VALUES (?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(conn -> {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, deal.getItemId());
            ps.setString(2, deal.getSellerName());
            ps.setString(3, deal.getBuyerName());
            ps.setString(4, deal.getStatus() != null ? deal.getStatus().name() : null);
            ps.setDouble(5, deal.getAgreedPrice());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            deal.setId(key.longValue());
        }
    }

    @Override
    public boolean update(Long id, Deal updated) {
        String sql = "UPDATE deal SET item_id=?, seller_name=?, buyer_name=?, status=?, agreed_price=? " +
                     "WHERE id=?";

        int rows = jdbcTemplate.update(sql,
                updated.getItemId(),
                updated.getSellerName(),
                updated.getBuyerName(),
                updated.getStatus() != null ? updated.getStatus().name() : null,
                updated.getAgreedPrice(),
                id
        );

        return rows > 0;
    }

    @Override
    public boolean deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM deal WHERE id = ?", id) > 0;
    }
}
