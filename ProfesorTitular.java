package com.mycompany.ejercicio4punto6;

public class ProfesorTitular extends Profesor {
    public int años = 0;

    protected void imprimir(){
        System.out.println("Es un Profesor Titular.");
    }
    
    protected void imprimirAños() {
        System.out.println("Años = " + años);
    }    
}