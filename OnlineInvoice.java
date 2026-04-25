/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.marketplacesimulation;

/**
 *
 * @author hp
 */
public class OnlineInvoice extends Invoice {
    public OnlineInvoice(int invoiceID) { super(invoiceID); }

    @Override
    public String generateOutput() {
        return "Generating Online Invoice #" + invoiceID + " [Emailed to Customer]";
    }
}