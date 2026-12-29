package com.example.leavemanagement.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.example.leavemanagement.LeaveService;
import com.example.leavemanagement.LeaveStatus;
import com.example.leavemanagement.LeaveType;
import com.example.leavemanagement.pages.LeaveDetailsPage;
import com.example.leavemanagement.pages.LeaveReportPage;
import com.example.leavemanagement.pages.ManagerApprovalPage;
import com.example.leavemanagement.pages.SubmitLeavePage;

/** Test cases written against page objects only; no test calls LeaveService directly. */
public class LeavePomTestNG {

    private SubmitLeavePage submitPage;
    private ManagerApprovalPage managerPage;
    private LeaveReportPage reportPage;

    @BeforeMethod
    public void openPages() {
        LeaveService service = new LeaveService();
        submitPage = new SubmitLeavePage(service);
        managerPage = new ManagerApprovalPage(service);
        reportPage = new LeaveReportPage(service);
    }

    @Test(priority = 1, description = "TC001 - Create valid leave request")
    public void POM_TC001_createValidLeaveRequest() {
        LeaveDetailsPage details = submitPage
                .enterEmployeeId("E123")
                .selectLeaveType(LeaveType.PAID)
                .enterDays(5)
                .enterReason("Vacation")
                .submit();

        assertNotNull(details.getRequestId());
        assertEquals(details.getEmployeeId(), "E123");
        assertEquals(details.getLeaveType(), LeaveType.PAID);
        assertEquals(details.getDays(), 5);
        assertEquals(details.getReason(), "Vacation");
        assertEquals(details.getStatus(), LeaveStatus.PENDING);
    }

    @Test(priority = 2, description = "TC002 - Create leave request with alternate type")
    public void POM_TC002_createLeaveRequestWithAlternateType() {
        LeaveDetailsPage details = submitPage.submitLeave("E124", LeaveType.SICK, 3, "Medical");

        assertEquals(details.getLeaveType(), LeaveType.SICK);
        assertEquals(details.getStatus(), LeaveStatus.PENDING);
    }

    @Test(priority = 3, description = "TC003 - View leave balance via stored requests")
    public void POM_TC003_viewLeaveBalance() {
        LeaveDetailsPage details = submitPage.submitLeave("E125", LeaveType.PAID, 4, "Annual leave");

        assertTrue(reportPage.hasRequest(details.getRequestId()));
        assertEquals(reportPage.getTotalRequests(), 1);
    }

    @Test(priority = 4, description = "TC004 - Submit leave request with reason")
    public void POM_TC004_submitLeaveRequestWithReason() {
        LeaveDetailsPage details = submitPage.submitLeave("E126", LeaveType.PAID, 2, "Family event");

        assertEquals(details.getReason(), "Family event");
        assertEquals(details.getStatus(), LeaveStatus.PENDING);
    }

    @Test(priority = 5, description = "TC005 - Manager approves pending request")
    public void POM_TC005_managerApprovesPendingRequest() {
        LeaveDetailsPage details = submitPage.submitLeave("E127", LeaveType.PAID, 5, "Conference");

        assertTrue(managerPage.approve(details.getRequestId()));
        assertEquals(details.getStatus(), LeaveStatus.APPROVED);
    }

    @Test(priority = 6, description = "TC006 - Manager rejects pending request")
    public void POM_TC006_managerRejectsPendingRequest() {
        LeaveDetailsPage details = submitPage.submitLeave("E128", LeaveType.SICK, 1, "Medical");

        assertTrue(managerPage.reject(details.getRequestId()));
        assertEquals(details.getStatus(), LeaveStatus.REJECTED);
    }

    @Test(priority = 7, description = "TC007 - Employee views approved status")
    public void POM_TC007_employeeViewsApprovedStatus() {
        LeaveDetailsPage details = submitPage.submitLeave("E129", LeaveType.PAID, 3, "Training");
        managerPage.approve(details.getRequestId());

        assertEquals(details.getStatus(), LeaveStatus.APPROVED);
    }

    @Test(priority = 8, description = "TC008 - Employee views rejected status")
    public void POM_TC008_employeeViewsRejectedStatus() {
        LeaveDetailsPage details = submitPage.submitLeave("E130", LeaveType.SICK, 2, "Medical");
        managerPage.reject(details.getRequestId());

        assertEquals(details.getStatus(), LeaveStatus.REJECTED);
    }

    @Test(priority = 9, description = "TC009 - Submit request with unpaid leave type")
    public void POM_TC009_submitUnpaidLeaveType() {
        LeaveDetailsPage details = submitPage.submitLeave("E131", LeaveType.UNPAID, 5, "Compassionate leave");

        assertEquals(details.getLeaveType(), LeaveType.UNPAID);
        assertEquals(details.getReason(), "Compassionate leave");
    }

    @Test(priority = 10, description = "TC010 - Generate leave usage report")
    public void POM_TC010_generateLeaveUsageReport() {
        submitPage.submitLeave("E132", LeaveType.PAID, 2, "Vacation");
        submitPage.submitLeave("E133", LeaveType.SICK, 1, "Medical");

        assertEquals(reportPage.getTotalRequests(), 2);
        assertEquals(reportPage.countByType(LeaveType.PAID), 1);
        assertEquals(reportPage.countByType(LeaveType.SICK), 1);
        assertEquals(reportPage.countByType(LeaveType.UNPAID), 0);
    }

    @Test(priority = 18, description = "TC018 - Manager cannot reject an already approved request")
    public void POM_TC018_managerCannotRejectApprovedRequest() {
        LeaveDetailsPage details = submitPage.submitLeave("E134", LeaveType.PAID, 2, "Vacation");
        managerPage.approve(details.getRequestId());

        assertFalse(managerPage.reject(details.getRequestId()));
        assertEquals(details.getStatus(), LeaveStatus.APPROVED);
    }

    @Test(priority = 21, description = "TC021 - Submit one day leave request")
    public void POM_TC021_submitOneDayLeaveRequest() {
        LeaveDetailsPage details = submitPage.submitLeave("E135", LeaveType.PAID, 1, "Personal");

        assertEquals(details.getDays(), 1);
        assertEquals(details.getStatus(), LeaveStatus.PENDING);
    }

    @Test(priority = 22, description = "TC022 - Generate report with no leave requests")
    public void POM_TC022_generateReportWithNoLeaveRequests() {
        assertEquals(reportPage.getTotalRequests(), 0);
    }
}
