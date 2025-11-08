/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main.java;

public class Usuario {
    private String nombre;
    private int id;
    private String password;

    public Usuario(String nombre, int id, String password) {
        this.nombre = nombre;
        this.id = id;
        this.password = password;
    }
    public String getNombre() {
        return nombre;
    }
    public void leerNota() {
        System.out.println("Leyendo nota...");
    }
    public void logear() {
        System.out.println("Usuario " + nombre + " logeado.");
    }

}
