package JavaAssign;
import java.util.*;
public class Employee {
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

	    public int getEmpId() { return empId; }
	    public String getName() { return name; }
	    public String getRole() { return role; }
	    public double getHourlyRate() { return hourlyRate; }
	    public String getBankAccount() { return bankAccount; }

	    public double computePay(double hoursWorked, double holidayHours) {
	        double regularHours = Math.min(40, hoursWorked);
	        double overtimeHours = Math.max(0, hoursWorked - 40);
	        return (regularHours * hourlyRate) + (overtimeHours * hourlyRate * 1.5) + (holidayHours * hourlyRate * 2);
	    }
	}

	// Manager class
	class Manager extends Employee {
	    public Manager(int empId, String name, String role, double hourlyRate, String bankAccount) {
	        super(empId, name, role, hourlyRate, bankAccount);
	    }

	    @Override
	    public double computePay(double hoursWorked, double holidayHours) {
	        double basePay = super.computePay(hoursWorked, holidayHours);
	        return basePay + 0.1 * basePay; // 10% bonus for managers
	    }

	    public void approveTimesheet(Timesheet sheet) {
	        sheet.setState("APPROVED");
	        System.out.println("Timesheet " + sheet.getSheetId() + " approved by " + name);
	    }
	}

	// Project class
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
	}

	// Timesheet class
	class Timesheet {
	    private int sheetId;
	    private int empId;
	    private String weekStart;
	    private String state;
	    private Map<String, Double> workHours;
	    private Map<String, Double> holidayHours;

	    public Timesheet(int sheetId, int empId, String weekStart) {
	        this.sheetId = sheetId;
	        this.empId = empId;
	        this.weekStart = weekStart;
	        this.state = "DRAFT";
	        this.workHours = new HashMap<>();
	        this.holidayHours = new HashMap<>();
	    }

	    public void logHours(String date, double hours) {
	        workHours.put(date, hours);
	    }

	    public void logHolidayHours(String date, double hours) {
	        holidayHours.put(date, hours);
	    }

	    public int getSheetId() { return sheetId; }
	    public int getEmpId() { return empId; }
	    public String getWeekStart() { return weekStart; }
	    public String getState() { return state; }
	    public void setState(String state) { this.state = state; }

	    public double getTotalHours() {
	        return workHours.values().stream().mapToDouble(Double::doubleValue).sum();
	    }

	    public double getHolidayHours() {
	        return holidayHours.values().stream().mapToDouble(Double::doubleValue).sum();
	    }
	}

	// PayrollService class
	class PayrollService {
	    public double computePay(Employee emp, Timesheet sheet) {
	        return emp.computePay(sheet.getTotalHours(), sheet.getHolidayHours());
	    }

	    public void generateSlip(Employee emp, Timesheet sheet, double pay) {
	        System.out.println("\n---- Payslip ----");
	        System.out.println("Employee: " + emp.getName());
	        System.out.println("Role: " + emp.getRole());
	        System.out.println("Hours Worked: " + sheet.getTotalHours());
	        System.out.println("Holiday Hours: " + sheet.getHolidayHours());
	        System.out.println("Total Pay: $" + pay);
	        System.out.println("Bank: " + emp.getBankAccount());
	        System.out.println("-----------------");
	    }

	    public void projectReport(Project project, List<Timesheet> timesheets) {
	        double totalHours = 0;
	        for (Timesheet ts : timesheets) {
	            totalHours += ts.getTotalHours();
	        }
	        System.out.println("Project: " + project.getName() + " | Client: " + project.getClient() + " | Hours: " + totalHours);
	    }
}
