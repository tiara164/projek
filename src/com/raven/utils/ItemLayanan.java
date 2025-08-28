/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

/**
 *
 * @author hirag
 */
public class ItemLayanan {
    private String namaLayanan;
    private String detail;
    private String satuan;
    private String harga;

    public ItemLayanan(String namaLayanan, String detail, String harga) {
        this.namaLayanan = namaLayanan;
        this.detail = detail;
        this.satuan = satuan;
        this.harga = harga;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public String getDetail() {
        return detail;
    }


    public String getHarga() {
        return harga;
    }
}

