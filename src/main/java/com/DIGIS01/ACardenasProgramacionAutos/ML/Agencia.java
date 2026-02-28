/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DIGIS01.ACardenasProgramacionAutos.ML;

import java.util.List;

/**
 *
 * @author digis
 */
public class Agencia {
    
    public int IdAgencion;
    public String Nombre;
    public int Empleados;
    public String Numero;
    
//    public com.DIGIS01.ACardenasProgramacionAutos.ML.Automovil Automovil;
    public List<com.DIGIS01.ACardenasProgramacionAutos.ML.Automovil> Automovil;


    public Agencia() {
    }
    

    public Agencia(int IdAgencion, String Nombre, int Empleados, String Numero) {
        this.IdAgencion = IdAgencion;
        this.Nombre = Nombre;
        this.Empleados = Empleados;
        this.Numero = Numero;
    }

    public int getIdAgencion() {
        return IdAgencion;
    }

    public void setIdAgencion(int IdAgencion) {
        this.IdAgencion = IdAgencion;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getEmpleados() {
        return Empleados;
    }

    public void setEmpleados(int Empleados) {
        this.Empleados = Empleados;
    }

    public String getNumero() {
        return Numero;
    }

    public void setNumero(String Numero) {
        this.Numero = Numero;
    }
    
    
    
}
