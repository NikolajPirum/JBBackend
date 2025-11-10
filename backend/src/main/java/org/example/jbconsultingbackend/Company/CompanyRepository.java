package org.example.jbconsultingbackend.Company;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<CompanyModel, Integer> {
    Optional<CompanyModel> findByName(String name);
}
