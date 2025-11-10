package org.example.jbconsultingbackend.Workshop;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.jbconsultingbackend.User.UserModel;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class WorkshopModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private LocalDate date;
    private String description;
    private String address;
    private String image;
    private String link;

    @ManyToMany(mappedBy = "workshops")
    private Set<UserModel> users = new HashSet<>();

}
