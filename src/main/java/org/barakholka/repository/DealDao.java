package org.barakholka.repository;

import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;

import java.util.List;

public interface DealDao {

    List<Deal> findAll();

    List<Deal> findByStatus(DealStatus status);

    List<Deal> findByItemId(Long itemId);

    Deal findById(Long id);

    void save(Deal deal);

    boolean update(Long id, Deal updated);

    boolean deleteById(Long id);
}
