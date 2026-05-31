/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Revista extends MaterialBiblioteca implements IPrestamo {
    private int numeroEdicion;
    private String categoria;

    public Revista() {
    }
    
    public Revista(int numeroEdicion, String categoria, String codigo, String titulo, String autor, String tipo, int anioPublicacion, boolean disponible) {
        super(codigo, titulo, autor, "Revista", anioPublicacion, disponible);
        this.numeroEdicion = numeroEdicion;
        this.categoria = categoria;
    }
    
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 1.00;    
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("REVISTA - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Autor: " + getAutor() + " | Anio de publicacion: " + getAnioPublicacion() +" | Numero edicion: " + numeroEdicion + " | Categoria: " + categoria);
    }
    
    @Override
    public void prestar() throws Exception {
        if (!isDisponible()) {
            throw new Exception("Material No Disponible! La revista ya se encuentra prestada.");
        } else {
            setDisponible(false);
            System.out.println("Material prestado con exito.");
        }
    }

    @Override
    public void devolver() {
        setDisponible(true);    
    }
}
