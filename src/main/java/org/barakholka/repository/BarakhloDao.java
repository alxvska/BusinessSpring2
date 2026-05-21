package org.barakholka.repository;

import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;

import java.util.List;

public interface BarakhloDao {

    List<Barakhlo> findAll();

    List<Barakhlo> findByCategory(BarakhloCategory category);

    Barakhlo findById(Long id);

    void save(Barakhlo item);

    boolean update(Long id, Barakhlo updated);

    boolean deleteById(Long id);
}
