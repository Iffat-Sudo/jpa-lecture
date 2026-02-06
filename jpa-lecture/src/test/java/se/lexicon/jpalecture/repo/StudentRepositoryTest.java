package se.lexicon.jpalecture.repo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import se.lexicon.jpalecture.entity.Student;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.*;


class StudentRepositoryTest {
    @Autowired

    private StudentRepository studentRepository;
    void testSaveStudent(){
        // Arrange: create a student instance
        Student student = new Student("Simon", "Elbrink", "simon@test.com");
        // Act: Save the student to the in-memory database
        Student saved = studentRepository.save(student);

        // Assert: Verify that the student was saved correctly with an ID
        assertThat(saved.getId()).isNotNull();
    }

}