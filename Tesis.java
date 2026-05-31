/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Tesis extends MaterialBiblioteca {
    private String tema;
    private String departamento;

    public Tesis() {
    }

    public Tesis(String tema, String departamento, String codigo, String titulo, String autor, String tipo, int anioPublicacion, boolean disponible) {
        super(codigo, titulo, autor, "Tesis", anioPublicacion, disponible);
        this.tema = tema;
        this.departamento = departamento;
    }
    
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.50; 
    }

    @Override
    public void mostrarInformacion() {
        
        System.out.println("TESIS - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Autor: " + getAutor() + " | Anio de publicacion: " + getAnioPublicacion() +" | Departamento: " + departamento + " | Tema: " + tema);
    }
    
}
