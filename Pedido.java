package com.mycompany.ejercicio127sobrecarga;

public class Pedido {
        //SOBRECARGA DE METODOS CALCULAR PERDIDO
    
    public void calcularPedido(String primerPlato, double costoPrimerPlato, String segundoPlato, double costoSegundoPlato, String bebida, double costoBebida) {
    double total = costoPrimerPlato + costoSegundoPlato + costoBebida;
    System.out.println("El costo de " + primerPlato + " + " + segundoPlato + " + " + bebida + " es = $" + total);
    }  
    
    //SOBRECARGA DE METODOS CALCULAR PERDIDO    
    public void calcularPedido(String primerPlato, double costoPrimerPlato, String bebida, double costoBebida){
        double total = costoPrimerPlato + costoBebida;
        System.out.println("El costo de " + primerPlato + " y " + bebida + " es = $" + total);
    }

    //SOBRECARGA DE METODOS CALCULAR PERDIDO
    public void calcularPedido(String primerPlato, double costoPrimerPlato, String segundoPlato, double costoSegundoPlato, String postre, double costoPostre, String bebida, double costoBebida) {
    double total = costoPrimerPlato + costoSegundoPlato + costoBebida + costoPostre;
    System.out.println("El costo de " + primerPlato + " + " + segundoPlato + " + " + bebida + " + " + postre + " es = $" + total);
    }  
}
