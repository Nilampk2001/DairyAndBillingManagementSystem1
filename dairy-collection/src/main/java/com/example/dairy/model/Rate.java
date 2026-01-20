package com.example.dairy.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String snfVevsthapan;
    private String fatSnf;
    private String fatDegree;
    private String fatDar;
    private String gaySnf;
    private String maihesSnf;
    private String fixDar;
}
