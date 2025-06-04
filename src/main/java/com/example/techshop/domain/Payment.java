package com.example.techshop.domain;

import jakarta.persistence.*;

@Entity
@Table()
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
}
