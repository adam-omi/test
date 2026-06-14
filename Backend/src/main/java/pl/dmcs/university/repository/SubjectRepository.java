package pl.dmcs.university.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.dmcs.university.model.Subject;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}