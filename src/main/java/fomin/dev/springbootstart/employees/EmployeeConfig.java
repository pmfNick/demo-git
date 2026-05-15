package fomin.dev.springbootstart.employees;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class EmployeeConfig {
    @Bean
    CommandLineRunner commandLineRunner(EmployeeRepository employeeRepository){
        return (args) ->{
            var studentList = List.of(new Employee( "Vasya", "Vasya@gmail.com",
                            LocalDate.of(2000,1,10),32000 ),
                    new Employee( "Dima", "Dima@gmail.com",
                            LocalDate.of(2001,1,10),111000 ));
            employeeRepository.saveAll(studentList);
        };
    }
}
