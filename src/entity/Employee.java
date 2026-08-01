package entity;

import java.sql.Date;

public class Employee {

    private int empId;
    private String firstName;
    private String lastName;
    private String gender;
    private int age;
    private String email; 
    private String phone;
    private String designation;
    private double salary;
    private Date hireDate;
    private String city;

    public Employee() {
    }

    public Employee(int empId, String firstName, String lastName, String gender,
                    int age, String email, String phone, String designation,
                    double salary, Date hireDate, String city) {

        this.empId = empId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.designation = designation;
        this.salary = salary;
        this.hireDate = hireDate;
        this.city = city;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Date getHireDate() {
        return hireDate;
    }

    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee [empId=" + empId +
                ", firstName=" + firstName +
                ", lastName=" + lastName +
                ", gender=" + gender +
                ", age=" + age +
                ", email=" + email +
                ", phone=" + phone +
                ", designation=" + designation +
                ", salary=" + salary +
                ", hireDate=" + hireDate +
                ", city=" + city + "]";
    }
}