package org.barakholka.repository;

import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DealRowMapper implements RowMapper<Deal> {

    @Override
    public Deal mapRow(ResultSet rs, int rowNum) throws SQLException {
        Long   id          = rs.getLong("id");
        Long   itemId      = rs.getLong("item_id");
        String sellerName  = rs.getString("seller_name");
        String buyerName   = rs.getString("buyer_name");
        String statusStr   = rs.getString("status");
        Double agreedPrice = rs.getDouble("agreed_price");

        DealStatus status = (statusStr != null) ? DealStatus.valueOf(statusStr) : null;

        return new Deal(id, itemId, sellerName, buyerName, status, agreedPrice);
    }
}
