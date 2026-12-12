package com.example.employee;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void testGetAllEmployees() {
        assertEquals(2, employeeService.getAllEmployees().size());
    }

    @Test
    void testGetEmployeeById() {
        Employee employee = employeeService.getEmployeeById(1);

        assertNotNull(employee);
        assertEquals("Arun", employee.getFirst_name());
    }

    @Test
    void testGetEmployeeByInvalidId() {
        Employee employee = employeeService.getEmployeeById(100);

        assertNull(employee);
    }

    @Test
    void testAddEmployee() {
        Employee employee = new Employee(
                3, "Ram", "Kumar",
                "ram@example.com", "Tester");

        employeeService.addEmployee(employee);

        assertEquals(3, employeeService.getAllEmployees().size());
    }

    @Test
    void testDeleteEmployee() {
        employeeService.deleteEmployee(1);

        assertEquals(1, employeeService.getAllEmployees().size());
    }
}