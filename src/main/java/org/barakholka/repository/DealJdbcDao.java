package org.barakholka.repository;

import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


@Repository
@Profile("jdbc")
public class DealJdbcDao implements DealDao {

    private final DataSource dataSource;
    private final DealRowMapper rowMapper = new DealRowMapper();

    public DealJdbcDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Deal> findAll() {
        String sql = "SELECT * FROM deal";
        List<Deal> result = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int rowNum = 0;
            while (rs.next()) {
                result.add(rowMapper.mapRow(rs, rowNum++));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all deals", e);
        }
        return result;
    }

    @Override
    public List<Deal> findByStatus(DealStatus status) {
        String sql = "SELECT * FROM deal WHERE status = ?";
        List<Deal> result = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                int rowNum = 0;
                while (rs.next()) {
                    result.add(rowMapper.mapRow(rs, rowNum++));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching deals by status", e);
        }
        return result;
    }

    @Override
    public List<Deal> findByItemId(Long itemId) {
        String sql = "SELECT * FROM deal WHERE item_id = ?";
        List<Deal> result = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                int rowNum = 0;
                while (rs.next()) {
                    result.add(rowMapper.mapRow(rs, rowNum++));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching deals by itemId", e);
        }
        return result;
    }

    @Override
    public Deal findById(Long id) {
        String sql = "SELECT * FROM deal WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rowMapper.mapRow(rs, 0);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching deal by id", e);
        }
        return null;
    }

    @Override
    public void save(Deal deal) {
        String sql = "INSERT INTO deal (item_id, seller_name, buyer_name, status, agreed_price) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, deal.getItemId());
            ps.setString(2, deal.getSellerName());
            ps.setString(3, deal.getBuyerName());
            ps.setString(4, deal.getStatus() != null ? deal.getStatus().name() : null);
            ps.setDouble(5, deal.getAgreedPrice());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    deal.setId(keys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error saving deal", e);
        }
    }

    @Override
    public boolean update(Long id, Deal updated) {
        String sql = "UPDATE deal SET item_id=?, seller_name=?, buyer_name=?, status=?, agreed_price=? " +
                     "WHERE id=?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, updated.getItemId());
            ps.setString(2, updated.getSellerName());
            ps.setString(3, updated.getBuyerName());
            ps.setString(4, updated.getStatus() != null ? updated.getStatus().name() : null);
            ps.setDouble(5, updated.getAgreedPrice());
            ps.setLong(6, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating deal", e);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM deal WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting deal", e);
        }
    }
}
