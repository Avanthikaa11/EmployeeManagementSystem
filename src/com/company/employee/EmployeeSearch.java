package com.company.employee;

public class EmployeeSearch {

    public void searchEmployee(Employee employee, int employeeId) {

        if (employee.getId() == employeeId) {

            System.out.println("Employee Found");
            employee.displayEmployee();

        } else {

            System.out.println("Employee Not Found");
            System.out.println("Employee Not Found");
            
        }
    }
}