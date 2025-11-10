package org.example.jbconsultingbackend.admin;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<AdminModel, Integer> {

    AdminModel findByUsername(String username);
}
