
package EmployeeLeaveManagementSystem;

public class LeaveService {

    public int getAvailableLeaves(Employee employee) {
        return employee.getTotalLeavesAllocated() - employee.getLeavesTaken();
    }


    public boolean applyLeave(Employee employee, int leaveRequestDays) {

        if (leaveRequestDays <= 0) {
            throw new IllegalArgumentException("Leave days must be greater than 0");
        }

        int availableLeaves = getAvailableLeaves(employee);

        if (leaveRequestDays <= availableLeaves) {
            employee.setLeavesTaken(employee.getLeavesTaken() + leaveRequestDays);
            return true;
        }

        return false;
    }


    public int getRemainingLeaves(Employee employee) {
        return getAvailableLeaves(employee);
    }
}
