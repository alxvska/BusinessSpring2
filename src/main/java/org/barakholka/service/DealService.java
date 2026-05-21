package org.barakholka.service;

import org.barakholka.entity.Deal;
import org.barakholka.enums.DealStatus;
import org.barakholka.exception.DealListEmptyException;
import org.barakholka.exception.DealNotFoundException;
import org.barakholka.repository.DealDao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealService {

    private final DealDao dao;

    public DealService(DealDao dao) {
        this.dao = dao;
    }

    public List<Deal> getAll(DealStatus status) {
        List<Deal> deals = (status == null) ? dao.findAll() : dao.findByStatus(status);

        if (deals.isEmpty()) {
            throw new DealListEmptyException("No deals found");
        }
        return deals;
    }

    public List<Deal> getByItemId(Long itemId) {
        List<Deal> deals = dao.findByItemId(itemId);
        if (deals.isEmpty()) {
            throw new DealListEmptyException("No deals found for item " + itemId);
        }
        return deals;
    }

    public Deal getById(Long id) {
        Deal deal = dao.findById(id);
        if (deal == null) {
            throw new DealNotFoundException("Deal with id " + id + " not found");
        }
        return deal;
    }

    public void create(Deal deal) {
        dao.save(deal);
    }

    /**
     * Обновляет только статус сделки (удобный вспомогательный метод).
     */
    public void updateStatus(Long id, DealStatus newStatus) {
        Deal existing = getById(id); // бросит DealNotFoundException если не найдена
        existing.setStatus(newStatus);
        dao.update(id, existing);
    }

    public void update(Long id, Deal updated) {
        boolean success = dao.update(id, updated);
        if (!success) {
            throw new DealNotFoundException("Deal with id " + id + " not found to update");
        }
    }

    public void delete(Long id) {
        boolean deleted = dao.deleteById(id);
        if (!deleted) {
            throw new DealNotFoundException("Deal with id " + id + " not found to delete");
        }
    }
}
