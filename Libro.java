/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Libro extends MaterialBiblioteca implements IPrestamo {
    private String genero;
    private int numeroPaginas;

    public Libro() {
    }

    public Libro(String genero, int numeroPaginas, String codigo, String titulo, String autor, String tipo, int anioPublicacion, boolean disponible) {
        super(codigo, titulo, autor, "Libro", anioPublicacion, disponible);
        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
    }
    
    

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }
    
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 0.5;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("LIBRO - Codigo: " + getCodigo() + " | Titulo: " + getTitulo() + " | Autor: " + getAutor() + " | Anio de publicacion: " + getAnioPublicacion() +" | Genero: " + genero + " | Numero de paginas: " + numeroPaginas);
    }    

    @Override
    public void prestar() throws Exception {
        if (!isDisponible()) {
            throw new Exception("Material No Disponible! El libro ya se encuentra prestado.");
        } else {
            setDisponible(false);
            System.out.println("Material prestado con éxito.");
        }    
    }

    @Override
    public void devolver() {
        setDisponible(true);
    }
}
