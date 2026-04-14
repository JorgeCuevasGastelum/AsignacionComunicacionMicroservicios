package com.mycompany.ejemploquarkus.entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Orden extends PanacheEntity {
    public Long productId;
    public String productName;
}