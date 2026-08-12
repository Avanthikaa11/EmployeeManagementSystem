package com.company.employee;

public class EmployeeValidator {

    public boolean validateEmployee(Employee employee) {

        if (employee.getId() <= 0) {
            System.out.println("Invalid Employee ID");
            return false;
        }

        if (employee.getName() == null ||
            employee.getName().trim().isEmpty()) {

            System.out.println("Invalid Employee Name");
            return false;
        }

        if (employee.getDepartment() == null ||
            employee.getDepartment().trim().isEmpty()) {

            System.out.println("Invalid Department");
            // return false;
        }

       return false;
    }
}