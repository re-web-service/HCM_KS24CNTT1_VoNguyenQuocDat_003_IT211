package com.rikkei.watchstore.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.DataOutput;

@Entity
@Table(name = "watches")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Watch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @Column(name = "model_name")
    private String model_name;

    @Column(name = "brand")
    private String brand;

    @Column(name = "price")
    private Double price;
    private enum movement_type {MECHANICAL, AUTOMATIC, QUARTZ};
    private enum status {IN_STOCK, SOLD, REPAIRING};
    private boolean is_deleted;


}

