package com.company.employee;

public class DepartmentService {

    public void displayDepartments() {

        Department engineering =
                new Department(1, "Engineering");

        Department testing =
                new Department(2, "Testing");

        Department hr =
                new Department(3, "Human Resources");

        engineering.displayDepartment();
        testing.displayDepartment();
        hr.displayDepartment();
    }
}