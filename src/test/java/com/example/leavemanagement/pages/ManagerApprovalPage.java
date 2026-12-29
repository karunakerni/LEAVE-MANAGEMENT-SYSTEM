package com.example.leavemanagement.pages;

import com.example.leavemanagement.LeaveService;

/** Manager's actions on submitted requests. */
public class ManagerApprovalPage extends BasePage {

    public ManagerApprovalPage(LeaveService service) {
        super(service);
    }

    /** Returns true if the request was approved, false if the service refused. */
    public boolean approve(String requestId) {
        return service.approveRequest(requestId);
    }

    /** Returns true if the request was rejected, false if the service refused. */
    public boolean reject(String requestId) {
        return service.rejectRequest(requestId);
    }
}
