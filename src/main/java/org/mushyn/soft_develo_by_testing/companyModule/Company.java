package org.mushyn.soft_develo_by_testing.companyModule;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class Company
    @version 1.0.0
    @since 13.03.2026 - 10.23
*/

public class Company {
    // parent for this company nullable, when there is no parent for this company
    private Company parent;
    private long employeesCount;

    public Company(Company parent, long employeesCount) {
        this.parent = parent;
        this.employeesCount = employeesCount;
    }

    public Company getParent() {
        return parent;
    }

    public long getEmployeesCount() {
        return employeesCount;
    }
}