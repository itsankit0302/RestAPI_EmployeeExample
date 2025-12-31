package in.Ankit.Repositry;



import org.springframework.data.jpa.repository.JpaRepository;

import in.Ankit.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
