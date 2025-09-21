package utils;

import model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeData {
    private static final List<Employee> employeeList = new ArrayList<>();

    static {
        // Add 3 default employees
        employeeList.add(new Employee(101, "John Doe", "john@example.com", "HR", 30000));
        employeeList.add(new Employee(102, "Jane Smith", "jane@example.com", "Finance", 32000));
        employeeList.add(new Employee(103, "Ali Khan", "ali@example.com", "IT", 35000));
    }

    public static void addEmployee(Employee emp) {
        employeeList.add(emp);
    }

    public static List<Employee> getEmployees() {
        return employeeList;
    }
    public static Employee getEmployeeById(int id) {
    for (Employee emp : employeeList) {
        if (emp.id == id) return emp;
    }
    return null;
}
}
