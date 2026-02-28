/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DIGIS01.ACardenasProgramacionAutos.ML;

public class Automovil {
    
    public int IdAuto;
    public String Marca;
    public String Modelo;

    public Automovil() {
    }

    
    public Automovil(int IdAuto, String Marca, String Modelo) {
        this.IdAuto = IdAuto;
        this.Marca = Marca;
        this.Modelo = Modelo;
    }

    public int getIdAuto() {
        return IdAuto;
    }

    public void setIdAuto(int IdAuto) {
        this.IdAuto = IdAuto;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }
    
    
    
    
    
}
