package org.barakholka.service;

import org.barakholka.exception.BarakhloAlreadyExistsException;
import org.barakholka.exception.BarakhloListEmptyException;
import org.barakholka.exception.BarakhloNotFoundException;
import org.barakholka.entity.Barakhlo;
import org.barakholka.enums.BarakhloCategory;
import org.barakholka.exception.RandomDeleteException;
import org.barakholka.repository.BarakhloDao;  // <-- теперь зависим от интерфейса, не конкретного класса
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class BarakhloService {

    // Зависим от интерфейса BarakhloDao, а не от конкретной реализации.
    // Spring сам подставит нужную реализацию (Jdbc или JdbcTemplate) по активному профилю.
    private final BarakhloDao dao;

    private final Random random = new Random();

    public BarakhloService(BarakhloDao dao) {
        this.dao = dao;
    }

    public List<Barakhlo> getAll(BarakhloCategory category) {
        List<Barakhlo> items;

        if (category == null) {
            items = dao.findAll();
        } else {
            items = dao.findByCategory(category);
        }

        if (items.isEmpty()) {
            throw new BarakhloListEmptyException("No barakhlo in db");
        }
        return items;
    }

    public Barakhlo getById(Long id) {
        Barakhlo item = dao.findById(id);
        if (item == null) {
            throw new BarakhloNotFoundException("No barakhlo with id " + id + " was found");
        }
        return item;
    }

    public void create(Barakhlo item) {
        boolean exists = dao.findAll().stream()
                .anyMatch(i -> i.getName().equals(item.getName()));
        if (exists) {
            throw new BarakhloAlreadyExistsException("Barakhlo " + item.getName() + " already exists!");
        }

        dao.save(item); // id теперь генерирует база данных (AUTO_INCREMENT)
    }

    public void update(Long id, Barakhlo updated) {
        boolean isSuccess = dao.update(id, updated);
        if (!isSuccess) {
            throw new BarakhloNotFoundException("No barakhlo with id " + id + " was found to update");
        }
    }

    public void delete(Long id) {
        int accidentDelete = random.nextInt(1, 3);
        if (accidentDelete == 1) {
            throw new RandomDeleteException("Your barakhlo was not deleted due to unexpected server error");
        }

        boolean deleted = dao.deleteById(id);
        if (!deleted) {
            throw new BarakhloNotFoundException("No barakhlo with id " + id + " was found to delete");
        }
    }
}
