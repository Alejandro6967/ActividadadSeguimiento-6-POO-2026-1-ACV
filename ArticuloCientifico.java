package com.mycompany.ejercicio2pnt11pag132;

public class ArticuloCientifico {
    public String titulo;
    public String autor;
    public String[] palabrasClaves = new String[3];
    public String publicacion;
    public int fecha;
    public String resumen;

    // Primer constructor
    public ArticuloCientifico(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Segundo constructor
    public ArticuloCientifico(String titulo, String autor, String[] palabrasClaves, String publicacion, int fecha) {
        this(titulo, autor);
        this.palabrasClaves = palabrasClaves;
        this.publicacion = publicacion;
        this.fecha = fecha;
    }

    // Tercer constructor
    public ArticuloCientifico(String titulo, String autor, String[] palabrasClaves, String publicacion, int fecha, String resumen) {
        this(titulo, autor, palabrasClaves, publicacion, fecha); 
        this.resumen = resumen;
    }

    public void imprimir() {
        System.out.println("Titulo del articulo = " + titulo);
        System.out.println("Autor del articulo = " + autor);
        System.out.println("Palabras clave = ");
        if (palabrasClaves != null) {
            for (int i = 0; i < palabrasClaves.length; i = i + 1) {
                System.out.println(palabrasClaves[i]);
            }
        }
        System.out.println("Publicacion = " + publicacion);
        System.out.println("Fecha = " + fecha);
        System.out.println("Resumen = " + resumen);
    }
    
    public void espacio() {
        System.out.println("============");
        System.out.println(" \n");
    }
}
