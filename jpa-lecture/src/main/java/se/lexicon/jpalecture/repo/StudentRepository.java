package se.lexicon.jpalecture.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.lexicon.jpalecture.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {

    List<Student> findByFirstName(String firstName);
    Optional<Student> findByEmail(String email);

    @Query (value = "SELECT s FROM Student s WHERE s.firstName = :firstName")
    List<Student> searchFindByFirstName(@Param("firstName")String firstName);

}
