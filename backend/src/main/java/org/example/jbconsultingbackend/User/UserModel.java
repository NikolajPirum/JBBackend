package org.example.jbconsultingbackend.User;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.jbconsultingbackend.Company.CompanyModel;
import org.example.jbconsultingbackend.Workshop.WorkshopModel;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private int phone;


    @ManyToOne
    @JoinColumn(name = "company_id")
    private CompanyModel company;




    @ManyToMany
    @JoinTable(
            name="user_workshop",
            joinColumns = @JoinColumn(name="bruger_id"),
            inverseJoinColumns = @JoinColumn(name="workshop_id")
    )
    private List<WorkshopModel> workshops;

}
