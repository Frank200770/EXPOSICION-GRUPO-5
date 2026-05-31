/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Prestamo {
    private Usuario usuario;
    private MaterialBiblioteca material;
    private int fechaPrestamo;
    private int fechaDevolucion;
    private double multa;

    public Prestamo(Usuario usuario, MaterialBiblioteca material, int anioPrestamo) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = anioPrestamo;
        this.multa = 0.0;
    }

    public MaterialBiblioteca getMaterial() { return material; }
    
    public void registrarDevolucion(int anioDevolucion, int diasRetraso) {
        this.fechaDevolucion = anioDevolucion;
        this.multa = material.calcularMulta(diasRetraso);
    }

    public void mostrarDetallePrestamo() {
        System.out.println("Usuario: " + usuario.getNombres() + " | Material: " + material.getTitulo() + " | Multa: $" + multa);
    }
}
