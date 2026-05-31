/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

import java.util.ArrayList;

/**
 *
 * @author panda
 */
public class Biblioteca {
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<MaterialBiblioteca> listaMateriales;
    private ArrayList<Prestamo> listaPrestamos;

    public Biblioteca(ArrayList<Usuario> listaUsuarios, ArrayList<MaterialBiblioteca> listaMateriales, ArrayList<Prestamo> listaPrestamos) {
        this.listaUsuarios = listaUsuarios;
        this.listaMateriales = listaMateriales;
        this.listaPrestamos = listaPrestamos;
    }

    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(ArrayList<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public ArrayList<MaterialBiblioteca> getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(ArrayList<MaterialBiblioteca> listaMateriales) {
        this.listaMateriales = listaMateriales;
    }

    public ArrayList<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }

    public void setListaPrestamos(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }
    
    // Dentro de Biblioteca.java

public void prestarMaterial(Usuario usuario, MaterialBiblioteca material, int anioActual) throws Exception {
    if (material.getTipo().equalsIgnoreCase("Tesis")) {
        throw new Exception("Accion Invalida! No se permite hacer prestamos de tesis.");
    }
    
    if (!material.isDisponible()) {
        throw new Exception("Material No Disponible! El material ya se encuentra prestado.");
    } else {
        material.setDisponible(false); 
        Prestamo nuevoPrestamo = new Prestamo(usuario, material, anioActual);
        listaPrestamos.add(nuevoPrestamo);
        System.out.println("Prestamo procesado con exito.");
    }
}
    
    public void agregarUsuario(Usuario u) {
        listaUsuarios.add(u);
    }
    
    public void agregarMaterial(MaterialBiblioteca m) {
        listaMateriales.add(m);
    }
    
    public void mostrarMateriales() {
        System.out.println("\n--- INVENTARIO DE MATERIALES ---");
        for (MaterialBiblioteca m : listaMateriales) {
            m.mostrarInformacion();
        }
    }

    public void mostrarPrestamos() {
        System.out.println("\n--- HISTORIAL DE PRESTAMOS ---");
        for (Prestamo p : listaPrestamos) {
            p.mostrarDetallePrestamo();
        }
    }
}
