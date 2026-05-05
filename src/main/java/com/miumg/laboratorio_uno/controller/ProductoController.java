/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miumg.laboratorio_uno.controller;

import com.miumg.laboratorio_uno.model.OrderDetail;
import com.miumg.laboratorio_uno.repository.ProductRepository;
import com.miumg.laboratorio_uno.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.List;

@Controller
public class ProductoController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CarritoService carritoService;

    // Esto hace que el contador en el HTML siempre tenga la lista actualizada
    @ModelAttribute("items")
    public List<OrderDetail> getCarritoItems() {
        return carritoService.getItems();
    }

    @GetMapping("/")
    public String verCatalogo(Model model) {
        model.addAttribute("productos", productRepository.findAll());
        return "index";
    }
}