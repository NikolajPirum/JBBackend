package org.example.jbconsultingbackend.Company;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public CompanyModel createCompanyByName(String name) {
        return companyRepository.findByName(name)
                .orElseGet(() -> companyRepository.save(new CompanyModel(0, name, null)));
    }

    @Override
    public List<CompanyModel> getAllCompanies() {
        return companyRepository.findAll();
    }
}
