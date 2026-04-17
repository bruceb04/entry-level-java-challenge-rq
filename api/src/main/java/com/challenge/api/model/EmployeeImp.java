package com.challenge.api.model;

import com.challenge.api.dto.CreateEmployeeRequest;
import java.time.Instant;
import java.util.UUID;

/*
 * Arbitrary Employee implementation
 * This acts as a placeholder for an actual Employee implementation
 * I'm choosing to only include very minimal input validation/sanitization in this
 * implementation, but it would be required for a production-ready implementation
 */

public class EmployeeImp implements Employee {

    private UUID uuid;
    private String firstName;
    private String lastName;
    private String fullName;
    private Integer salary;
    private Integer age;
    private String jobTitle;
    private String email;
    private Instant contractHireDate;
    private Instant contractTerminationDate;

    public EmployeeImp() {} // Default constructor

    /*
     * Creates a new EmployeeImp from a CreateEmployeeRequest
     * @param request the CreateEmployeeRequest to create the EmployeeImp from
     * @return the new EmployeeImp
     *
     * Uses the CreateEmployeeRequest DTO to set the EmployeeImp's properties
     */
    public static EmployeeImp fromRequest(CreateEmployeeRequest request) {
        EmployeeImp employee = new EmployeeImp();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(buildFullName(request.getFirstName(), request.getLastName()));
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(request.getContractHireDate());
        employee.setContractTerminationDate(null);
        return employee;
    }

    /*
     * Builds a full name from a first and last name
     * @param firstName the first name
     * @param lastName the last name
     * @return the full name
     *
     */
    public static String buildFullName(String firstName, String lastName) {
        String firstSafe = firstName == null ? "" : firstName.trim();
        String lastSafe = lastName == null ? "" : lastName.trim();
        return firstSafe + " " + lastSafe;
    }

    /* Getters and setters for the EmployeeImp's properties */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    @Override
    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public Integer getSalary() {
        return salary;
    }

    @Override
    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override
    public Integer getAge() {
        return age;
    }

    @Override
    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String getJobTitle() {
        return jobTitle;
    }

    @Override
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public Instant getContractHireDate() {
        return contractHireDate;
    }

    @Override
    public void setContractHireDate(Instant contractHireDate) {
        this.contractHireDate = contractHireDate;
    }

    @Override
    public Instant getContractTerminationDate() {
        return contractTerminationDate;
    }

    @Override
    public void setContractTerminationDate(Instant contractTerminationDate) {
        this.contractTerminationDate = contractTerminationDate;
    }
}
