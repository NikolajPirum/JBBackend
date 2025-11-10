package org.example.jbconsultingbackend.Company;


import java.util.List;

public interface CompanyService{
    CompanyModel createCompanyByName(String name);
    List<CompanyModel> getAllCompanies();
}
