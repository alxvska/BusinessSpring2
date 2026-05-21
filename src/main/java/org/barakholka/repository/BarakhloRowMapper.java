package org.barakholka.repository;

import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;
import org.barakholka.enums.BarakhloState;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;


public class BarakhloRowMapper implements RowMapper<Barakhlo> {

    @Override
    public Barakhlo mapRow(ResultSet rs, int rowNum) throws SQLException {
        Long id          = rs.getLong("id");
        String name      = rs.getString("name");
        String catStr    = rs.getString("category");
        String stateStr  = rs.getString("state");
        String desc      = rs.getString("description");
        double price     = rs.getDouble("price");

        BarakhloCategory category = (catStr != null) ? BarakhloCategory.valueOf(catStr) : null;
        BarakhloState state       = (stateStr != null) ? BarakhloState.valueOf(stateStr)  : null;

        return new Barakhlo(id, name, category, state, desc, price);
    }
}
