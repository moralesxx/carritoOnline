/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miumg.laboratorio_uno.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detalles_orden")
@Data
public class OrderDetail {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Integer quantity;
    private Double price; // Precio al momento de la compra
    
    @ManyToOne
    private Order order;
    
    @ManyToOne
    private Product product;
}