package org.mushyn.soft_develo_by_testing.companyModule;/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class CompanyServiceImpl
    @version 1.0.0
    @since 13.03.2026 - 10.23
*/

import java.util.List;

public class CompanyServiceImpl implements ICompanyService {

    @Override
    public Company getTopLevelParent(Company company) {

        if (company == null) {
            return null;
        }

        Company current = company;

        while (current.getParent() != null) {
            current = current.getParent();
        }

        return current;
    }

    @Override
    public long getEmployeeCountForCompanyAndChildren(Company company, List<Company> companies) {
        return 0;
    }
}