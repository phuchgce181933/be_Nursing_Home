package com.example.nursing_home.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "family_resident")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyResident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // user có role FAMILY
    @ManyToOne
    @JoinColumn(name = "family_user_id")
    private User familyUser;

    @ManyToOne
    private Resident resident;

    private String relationship;
    // con, cháu, vợ/chồng...

    private Boolean isPrimary; // người đại diện chính

    private Boolean active;
}
