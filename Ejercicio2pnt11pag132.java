package com.mycompany.ejercicio2pnt11pag132;

public class Ejercicio2pnt11pag132 {

    public static void main(String args[]) {
        String[] palabrasClaves = {"Fisica", "Espacio", "Tiempo"};

        ArticuloCientifico articulo1 = new ArticuloCientifico("La teoria especial de la relatividad 1", "Albert Einstein", palabrasClaves, "Anales de Fisica", 1913, "Las leyes de la fisica son las mismas en todos los sistemas de referencia inerciales.");
        articulo1.imprimir();
        articulo1.espacio();             
        
        ArticuloCientifico articulo2 = new ArticuloCientifico("La teoria especial de la relatividad 2", "Albert Einstein");
        articulo2.imprimir();
        articulo2.espacio();     
        
        ArticuloCientifico articulo3 = new ArticuloCientifico("La teoria especial de la relatividad 3", "Albert Einstein", palabrasClaves, "Anales de Fisica", 1913);
        articulo3.imprimir();
        articulo3.espacio();     
    }
}
    