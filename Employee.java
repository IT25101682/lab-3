package Question03;

import java.util.Scanner;

class Employee {
    private int empId;
    private String name;
    private double basicSalary;
    private int rating;
    public Employee(int empId, String name, double basicSalary, int rating) {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.rating = (rating >= 1 && rating <= 5) ? rating : 1;
    }

            public double calculateBonus() {
                switch (rating) {
                    case 5:
                        return basicSalary * 0.20;
                    case 4:
                        return basicSalary * 0.15;
                    case 3:
                        return basicSalary * 0.10;
                    case 2:
                        return basicSalary * 0.05;
                    default:
                        return 0;
                }
            }

            public double calculateTotalSalary() {
                return basicSalary + calculateBonus();
            }

            public void displayDetails() {
                System.out.println("Employee ID: " + empId);
                System.out.println("Name: " + name);
                System.out.println("Bonus: " + calculateBonus());
                System.out.println("Total Salary: " + calculateTotalSalary());
            }
        }




