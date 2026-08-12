package com.company.employee;

public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee(101, "AVANTHIKA", "Engineering");

        System.out.println("Employee Management System");
        System.out.println("--------------------------");

        employee.displayEmployee();
    }
}