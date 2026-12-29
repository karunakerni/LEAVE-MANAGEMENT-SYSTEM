package com.example.leavemanagement.pages;

import com.example.leavemanagement.LeaveRequest;
import com.example.leavemanagement.LeaveService;
import com.example.leavemanagement.LeaveType;

/** Leave request form: fill in the fields, then submit. */
public class SubmitLeavePage extends BasePage {

    private String employeeId;
    private LeaveType leaveType;
    private int days;
    private String reason;

    public SubmitLeavePage(LeaveService service) {
        super(service);
    }

    public SubmitLeavePage enterEmployeeId(String employeeId) {
        this.employeeId = employeeId;
        return this;
    }

    public SubmitLeavePage selectLeaveType(LeaveType leaveType) {
        this.leaveType = leaveType;
        return this;
    }

    public SubmitLeavePage enterDays(int days) {
        this.days = days;
        return this;
    }

    public SubmitLeavePage enterReason(String reason) {
        this.reason = reason;
        return this;
    }

    /** Submits the form and moves to the details of the new request. */
    public LeaveDetailsPage submit() {
        LeaveRequest request = service.submitRequest(employeeId, leaveType, days, reason);
        return new LeaveDetailsPage(service, request.getId());
    }

    /** Fills in every field and submits. */
    public LeaveDetailsPage submitLeave(String employeeId, LeaveType leaveType, int days, String reason) {
        return enterEmployeeId(employeeId)
                .selectLeaveType(leaveType)
                .enterDays(days)
                .enterReason(reason)
                .submit();
    }
}
