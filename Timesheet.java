package JavaAssign;

import java.util.HashMap;
import java.util.Map;

public class Timesheet {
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

    public void logHours(String date, double startTime, double endTime) {
        workHours.put(date, endTime - startTime);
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

