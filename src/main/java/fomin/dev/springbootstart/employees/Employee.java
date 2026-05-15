package fomin.dev.springbootstart.employees;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "employee")
public class Employee {


    @Id
    @SequenceGenerator(name = "employee_sequence",
    sequenceName = "employee_sequence",
    allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,
    generator = "employee_sequence")
    private Long id;

    private String name;

    private String email;

    private LocalDate birthDate;

    @Transient
    private Integer age;

    private Integer salary;

    public Employee() {
    }

    public Employee( String name, String email, LocalDate birthDate, Integer salary) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.salary = salary;
        this.age = Period.between( birthDate, LocalDate.now()).getYears();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public Integer getAge() {{
        if (age == null){
            this.age = Period.between( birthDate, LocalDate.now()).getYears();
        }
    }
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", birthDate=" + birthDate +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}
