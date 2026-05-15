package fomin.dev.springbootstart.employees;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees(){


        return employeeRepository.findAll();
    };

    public Employee createEmployee(Employee employee)  {
        // unique email + salary > 5000
        if (employeeRepository.findByEmail(employee.getEmail()).isPresent()){
            throw new IllegalArgumentException("Email already taken");
        }
        if (employee.getSalary() <= 5000){
            throw  new IllegalArgumentException("Salary need be > 5000");
        }
        if (employee.getId() !=null){
            throw  new IllegalArgumentException("u cant set id");
        }
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        if (employeeRepository.findById(id).isEmpty()){
            throw  new IllegalArgumentException("Employee nopt found ");
        }
        employeeRepository.deleteById(id);
    }
    @Transactional
    public void updateEmployee(Long id, String email, Integer salary) {
        var employee =employeeRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Emps not found"));

        if (email!= null && !email.isEmpty() && !email.equals(employee.getEmail())){
            Optional<Employee> employee1 = employeeRepository.findByEmail(email);
            if (employee1.isPresent()){
                throw new IllegalArgumentException("Email already taken");
            }
            employee.setEmail(email);
        }
        if (salary!=null){
            if (salary<=5000){
                throw new IllegalArgumentException("Salary must be bigger then 500");
            }
            employee.setSalary(salary);
        }
    }
}
