package com.example.leavemanagement.pages;

import com.example.leavemanagement.LeaveRequest;
import com.example.leavemanagement.LeaveService;
import com.example.leavemanagement.LeaveStatus;
import com.example.leavemanagement.LeaveType;

/** Employee's view of one request. Every getter reads the stored request from the service. */
public class LeaveDetailsPage extends BasePage {

    private final String requestId;

    public LeaveDetailsPage(LeaveService service, String requestId) {
        super(service);
        this.requestId = requestId;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getEmployeeId() {
        return storedRequest().getEmployeeId();
    }

    public LeaveType getLeaveType() {
        return storedRequest().getType();
    }

    public int getDays() {
        return storedRequest().getDays();
    }

    public String getReason() {
        return storedRequest().getReason();
    }

    public LeaveStatus getStatus() {
        return storedRequest().getStatus();
    }

    private LeaveRequest storedRequest() {
        LeaveRequest request = service.getRequest(requestId);
        if (request == null) {
            throw new IllegalStateException("No leave request found with id " + requestId);
        }
        return request;
    }
}
