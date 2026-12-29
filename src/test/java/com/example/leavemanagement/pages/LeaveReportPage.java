package com.example.leavemanagement.pages;

import com.example.leavemanagement.LeaveService;
import com.example.leavemanagement.LeaveType;

/** Summary of all stored requests. */
public class LeaveReportPage extends BasePage {

    public LeaveReportPage(LeaveService service) {
        super(service);
    }

    public int getTotalRequests() {
        return service.getAllRequests().size();
    }

    public boolean hasRequest(String requestId) {
        return service.getAllRequests().containsKey(requestId);
    }

    public long countByType(LeaveType type) {
        return service.getAllRequests().values().stream()
                .filter(request -> request.getType() == type)
                .count();
    }
}
