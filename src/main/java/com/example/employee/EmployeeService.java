
package com.example.employee;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1, "Arun", "Kumar",
                "arun.kumar@example.com", "Developer"));

        employees.add(new Employee(2, "John", "Doe",
                "john.doe@example.com", "Manager"));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeById(int id) {
        return employees.stream()
                .filter(employee -> employee.getEmployee_id() == id)
                .findFirst()
                .orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    public Employee updateEmployee(int id, Employee updatedEmployee) {
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployee_id() == id) {
                employees.set(i, updatedEmployee);
                return updatedEmployee;
            }
        }
        return null;
    }

    public void deleteEmployee(int id) {
        employees.removeIf(
                employee -> employee.getEmployee_id() == id);
    }
}
