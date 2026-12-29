package com.example.leavemanagement.pages;

import com.example.leavemanagement.LeaveService;

/** Common parent of all page objects. Holds the application under test. */
public abstract class BasePage {

    protected final LeaveService service;

    protected BasePage(LeaveService service) {
        this.service = service;
    }
}
