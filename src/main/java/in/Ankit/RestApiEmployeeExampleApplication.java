package in.Ankit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestApiEmployeeExampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestApiEmployeeExampleApplication.class, args);
	}

}
//postman by using perfrom curd opration

/*
 * # Get all employees
curl http://localhost:8080/api/employees

# Get employee by ID
curl http://localhost:8080/api/employees/1

# Create new employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"name":"Charlie", "department":"Sales", "salary":55000}'

# Update employee
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice Johnson", "department":"HR", "salary":62000}'

# Delete employee
curl -X DELETE http://localhost:8080/api/employees/1

 * 
 */
