package com.praveenkusuluri;
import jakarta.persistence.*;

@Entity
@Table(name="Employees")
public class Employee{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String name;

    @Column(length = 100)
    private String designation;

    private Double salary;

    @Column(length = 100)
    private String department;

    private Integer experience;

    public Employee() {}

    public Employee(String name, String designation, Double salary, String department, Integer experience) {
        this.name = name;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
        this.experience = experience;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public int getExperience() { return experience; }

    public void setName(String name) { this.name = name; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setDepartment(String department) { this.department = department; }
    public void setExperience(int experience) { this.experience = experience; }
}