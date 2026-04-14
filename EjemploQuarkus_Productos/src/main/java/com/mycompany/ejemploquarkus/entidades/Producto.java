package com.mycompany.ejemploquarkus.entidades;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Producto extends PanacheEntity {
    public String name;
    public double price;
}
    
