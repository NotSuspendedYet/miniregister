package ru.fa.miniregister;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import ru.fa.miniregister.domain.RecordEntity;
import ru.fa.miniregister.domain.RecordStatus;
import ru.fa.miniregister.repo.RecordRepository;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class RecordRepositoryTest {

    @Autowired
    RecordRepository repo;

    @Test
    void saveAndFind() {
        RecordEntity saved = repo.save(new RecordEntity("Обращение 1", "Описание 1", RecordStatus.NEW));
        assertNotNull(saved.getId());

        RecordEntity found = repo.findById(saved.getId()).orElseThrow();
        assertEquals("Обращение 1", found.getTitle());
        assertEquals(RecordStatus.NEW, found.getStatus());
    }
}
