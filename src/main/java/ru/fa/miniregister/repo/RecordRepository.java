package ru.fa.miniregister.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.fa.miniregister.domain.RecordEntity;

/**
 * Репозиторий для работы с сущностью обращений в БД.
 */
public interface RecordRepository extends JpaRepository<RecordEntity, Long> {
}
