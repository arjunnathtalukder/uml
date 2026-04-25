/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.marketplacesimulation;

/**
 *
 * @author hp
 */
public class PhysicalProduct extends Product {
    private double weight;
    private double shippingCost;

    public PhysicalProduct(int productID, String name, double price, int stockQuantity, double weight, double shippingCost) {
        super(productID, name, price, stockQuantity);
        this.weight = weight;
        this.shippingCost = shippingCost;
    }

    @Override
    public double calculateFinalPrice() {
        return price + shippingCost; 
    }
}