package ru.fa.miniregister.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.fa.miniregister.domain.RecordEntity;
import ru.fa.miniregister.repo.RecordRepository;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Сервис для управления обращениями.
 */
@Service
public class RecordService {

    private final RecordRepository repo;

    // Конструкторная инъекция (DI/IoC)
    public RecordService(RecordRepository repo) {
        this.repo = repo;
    }

    public List<RecordEntity> findAll() {
        return repo.findAll();
    }

    public RecordEntity findById(long id) {
        return repo.findById(id).orElseThrow(() ->
                new NoSuchElementException("Обращение не найдено: id=" + id));
    }

    @Transactional
    public RecordEntity create(RecordEntity record) {
        return repo.save(record);
    }

    @Transactional
    public void delete(long id) {
        if (!repo.existsById(id)) {
            throw new NoSuchElementException("Обращение не найдено: id=" + id);
        }
        repo.deleteById(id);
    }
}
