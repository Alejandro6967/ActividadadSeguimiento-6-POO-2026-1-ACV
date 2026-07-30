package com.mycompany.ejercicio127sobrecarga;

public class Ejercicio127Sobrecarga {

    public static void main(String[] args) {
    Pedido pedido1 = new Pedido();
    pedido1.calcularPedido("Sancocho", 5000, "Gaseosa", 2000);
    
    Pedido pedido2 = new Pedido();
    pedido2.calcularPedido("Crema de verduras", 5000, "Churrasco", 6000, "Gaseosa", 2000);
    
    Pedido pedido3 = new Pedido();
    pedido3.calcularPedido("Crema de espinacas", 5000,"Salmon",10000,"Tiramisu",5000,"Gaseosa",2000);
    }
}
