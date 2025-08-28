/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

/**
 *
 * @author hirag
 */
public class Pengeluaran {
    public String nama;
    public int qty;
    public int harga;
    public int total;
    public Pengeluaran(String nama, int qty, int harga) {
        this.nama = nama;
        this.qty = qty;
        this.harga = harga;
        this.total = qty * harga;
    }
}
