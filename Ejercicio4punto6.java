package com.mycompany.ejercicio4punto6;

public class Ejercicio4punto6 {

    public static void main(String[] args) {
        Profesor profesor1 = new Profesor();
        profesor1.imprimir();
        profesor1.espaciado();
        
        ProfesorTitular profesor2 = new ProfesorTitular();
        profesor2.años = 15;        
        profesor2.imprimir();
        profesor2.imprimirAños();
        profesor2.espaciado();
    }    
}