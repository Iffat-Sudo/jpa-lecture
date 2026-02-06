package se.lexicon.jpalecture;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.lexicon.jpalecture.entity.Address;
import se.lexicon.jpalecture.entity.AddressRepository;
import se.lexicon.jpalecture.entity.Student;
import se.lexicon.jpalecture.repo.StudentRepository;

@Component
public class AppCommandLineRunner implements CommandLineRunner {
    StudentRepository studentRepository;
    AddressRepository addressRepository;

    public AppCommandLineRunner(StudentRepository studentRepository, AddressRepository addressRepository) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Student john = studentRepository.save(new Student("John", "Doe", "john@test.com"));

        Address stockholm = addressRepository.save(new Address("Nygatan 1", "Stockholm", "12345"));


        studentRepository.save(john);

    }


}

