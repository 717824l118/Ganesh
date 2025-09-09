package aas;

import java.util.*;

//Employee class
class Employee {
 protected int empId;
 protected String name;
 protected String role;
 protected double hourlyRate;
 protected String bankAccount;

 public Employee(int empId, String name, String role, double hourlyRate, String bankAccount) {
     this.empId = empId;
     this.name = name;
     this.role = role;
     this.hourlyRate = hourlyRate;
     this.bankAccount = bankAccount;
 }

 // Getters
 public int getEmpId() { return empId; }
 public String getName() { return name; }
 public String getRole() { return role; }
 public double getHourlyRate() { return hourlyRate; }
 public String getBankAccount() { return bankAccount; }

 // Method to compute pay (can be overridden)
 public double computePay(int hoursWorked) {
     return hoursWorked * hourlyRate;
 }

 @Override
 public String toString() {
     return empId + " - " + name + " (" + role + ")";
 }
}

//Manager inherits Employee
class Manager extends Employee {
 public Manager(int empId, String name, double hourlyRate, String bankAccount) {
     super(empId, name, "Manager", hourlyRate, bankAccount);
 }

 // Override computePay (e.g. extra bonus for managers)
 @Override
 public double computePay(int hoursWorked) {
     return (hoursWorked * hourlyRate) + 1000; // bonus
 }

 // Approve timesheet
 public void approveTimesheet(Timesheet ts) {
     ts.setState("Approved");
     System.out.println("Manager approved timesheet of Employee " + ts.getEmpId());
 }
}

//Project class
class Project {
 private int projectId;
 private String name;
 private String client;
 private double billableRate;

 public Project(int projectId, String name, String client, double billableRate) {
     this.projectId = projectId;
     this.name = name;
     this.client = client;
     this.billableRate = billableRate;
 }

 public int getProjectId() { return projectId; }
 public String getName() { return name; }
 public String getClient() { return client; }
 public double getBillableRate() { return billableRate; }

 @Override
 public String toString() {
     return projectId + " - " + name + " (Client: " + client + ")";
 }
}

//Timesheet class
class Timesheet {
 private int sheetId;
 private int empId;
 private Map<String, Integer> entries; // date -> hours worked
 private String weekStart;
 private String state;

 public Timesheet(int sheetId, int empId, String weekStart) {
     this.sheetId = sheetId;
     this.empId = empId;
     this.weekStart = weekStart;
     this.entries = new HashMap<>();
     this.state = "Pending";
 }

 public int getEmpId() { return empId; }
 public String getState() { return state; }
 public void setState(String state) { this.state = state; }

 // Method overloading: logHours
 public void logHours(String date, int hours) {
     entries.put(date, entries.getOrDefault(date, 0) + hours);
 }

 public void logHours(String startDate, String endDate, int hoursPerDay) {
     // simple simulation (not actual date calculation)
     entries.put(startDate + "-" + endDate, hoursPerDay);
 }

 public int getTotalHours() {
     return entries.values().stream().mapToInt(Integer::intValue).sum();
 }

 @Override
 public String toString() {
     return "Timesheet ID: " + sheetId + " | EmpID: " + empId + " | Week: " + weekStart + " | State: " + state;
 }
}

//PayrollService class
class PayrollService {
 public double computePay(Employee emp, Timesheet ts) {
     return emp.computePay(ts.getTotalHours());
 }

 public void generateSlip(Employee emp, Timesheet ts) {
     double pay = computePay(emp, ts);
     System.out.println("----- Pay Slip -----");
     System.out.println("Employee: " + emp.getName() + " (" + emp.getRole() + ")");
     System.out.println("Bank Account: " + emp.getBankAccount());
     System.out.println("Total Hours: " + ts.getTotalHours());
     System.out.println("Gross Pay: " + pay);
     System.out.println("--------------------\n");
 }
}

//Main class
public class Ass {
 public static void main(String[] args) {
     // Create Employees
     Employee e1 = new Employee(101, "Alice", "Developer", 500, "AXIS123");
     Manager m1 = new Manager(201, "Bob", 800, "SBI456");

     // Create Project
     Project p1 = new Project(1, "Payroll System", "ABC Corp", 1000);

     // Create Timesheet for Alice
     Timesheet ts1 = new Timesheet(1, e1.getEmpId(), "2025-09-01");
     ts1.logHours("2025-09-01", 8);
     ts1.logHours("2025-09-02", 7);
     ts1.logHours("2025-09-03", "2025-09-05", 6); // method overloading

     System.out.println(ts1);

     // Manager approves timesheet
     m1.approveTimesheet(ts1);

     // Payroll
     PayrollService ps = new PayrollService();
     ps.generateSlip(e1, ts1);
     ps.generateSlip(m1, ts1); // polymorphism
 }
}