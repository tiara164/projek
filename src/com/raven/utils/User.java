/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

/**
 *
 * @author hirag
 */
public class User {
    public static String nama;
    public static String id;
    
    public static void setNama(String nama){
        User.nama = nama;
    }
    
    public static void setId(String id){
        User.id = id;
    }
    
    public static String getNama(){
        return nama;
    }
    
    public  static String getId(){
        return id;
    }
}
