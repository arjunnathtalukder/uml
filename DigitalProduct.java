/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.marketplacesimulation;

/**
 *
 * @author hp
 */
public class DigitalProduct extends Product {
    private int fileSize;
    private String downloadLink;

    public DigitalProduct(int productID, String name, double price, int stockQuantity, int fileSize, String downloadLink) {
        super(productID, name, price, stockQuantity);
        this.fileSize = fileSize;
        this.downloadLink = downloadLink;
    }

    @Override
    public double calculateFinalPrice() {
        return price; 
    }
}