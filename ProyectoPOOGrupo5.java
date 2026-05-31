    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectopoogrupo5;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
/**
 *
 * @author panda
 */
public class ProyectoPOOGrupo5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Inicializacion de las listas y la biblioteca 
        ArrayList<Usuario> usuariosBase = new ArrayList<>();
        ArrayList<MaterialBiblioteca> materialesBase = new ArrayList<>();
        ArrayList<Prestamo> prestamosBase = new ArrayList<>();
        
        Biblioteca biblioteca = new Biblioteca(usuariosBase, materialesBase, prestamosBase);
        
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        
        do {
            System.out.println("\n==========================================================");
            System.out.println("    SISTEMA DE GESTION DE BIBLIOTECA - ESPE [GRUPO 5]");
            System.out.println("==========================================================");
            System.out.println("1. Registrar nuevo Material (Libro / Revista / Tesis)");
            System.out.println("2. Registrar nuevo Usuario (Estudiante / Docente)");
            System.out.println("3. Solicitar Prestamo de Material (Transaccional)");
            System.out.println("4. Devolver Material");
            System.out.println("5. Mostrar Catalogo de Materiales");
            System.out.println("6. Mostrar Lista de Usuarios Registrados");
            System.out.println("7. Salir del Sistema");
            System.out.println("Seleccione una opcion (1-7): ");
            
            try {
                opcion = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println(">> Error: Por favor, ingrese un número entero valido.");
                sc.nextLine();
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\n--- REGISTRO DE MATERIAL BIBLIOTECA ---");
                    System.out.println("Que tipo de material desea registrar?");
                    System.out.println("1. Libro\n2. Revista\n3. Tesis");
                    System.out.print("Seleccion: ");
                    String tipoMat = sc.nextLine();

                    System.out.print("Ingrese el codigo unico: ");
                    String cod = sc.nextLine();
                    System.out.print("Ingrese el titulo: ");
                    String tit = sc.nextLine();
                    System.out.print("Ingrese el autor: "); 
                    String aut = sc.nextLine();
                    
                    try {
                        System.out.print("Ingrese el anio de publicacion: ");
                        int anio = sc.nextInt();
                        sc.nextLine(); 

                        if (anio > 2026) {
                            throw new Exception("Anio Invalido! No se permite registrar materiales con anios futuros.");
                        }

                        if (tipoMat.equals("1")) {
                            System.out.print("Ingrese el genero literario: ");
                            String gen = sc.nextLine();
                            System.out.print("Ingrese el numero de paginas: ");
                            int pag = sc.nextInt();
                            sc.nextLine();
                            
                            Libro nuevoLibro = new Libro(gen, pag, cod, tit, aut, "Libro", anio, true);
                            biblioteca.agregarMaterial(nuevoLibro);
                            System.out.println("Libro aniadido con exito!");

                        } else if (tipoMat.equals("2")) {
                            System.out.print("Ingrese el numero de edicion: ");
                            int edicion = sc.nextInt();
                            sc.nextLine(); 
                            System.out.print("Ingrese la categoria: ");
                            String cat = sc.nextLine();
                            
                            Revista nuevaRevista = new Revista(edicion, cat, cod, tit, aut, "Revista", anio, true);
                            biblioteca.agregarMaterial(nuevaRevista);
                            System.out.println("Revista aniadida con exito!");

                        } else if (tipoMat.equals("3")) {
                            System.out.print("Ingrese el tema de la tesis: ");
                            String tema = sc.nextLine();
                            System.out.print("Ingrese el departamento academico: ");
                            String depto = sc.nextLine();
                            
                            Tesis nuevaTesis = new Tesis(tema, depto, cod, tit, aut, "Tesis", anio, true);
                            biblioteca.agregarMaterial(nuevaTesis);
                            System.out.println("Tesis aniadida con exito!");
                        } else {
                            System.out.println("Opcion de material no valida.");
                        }
                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Error de formato, el anio y los valores numericos deben ser enteros.");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("Excepcion controlada: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("\n--- REGISTRO DE USUARIO ---");
                    System.out.println("Que tipo de usuario desea registrar?");
                    System.out.println("1. Estudiante\n2. Docente");
                    System.out.print("Seleccion: ");
                    String tipoUsu = sc.nextLine();

                    System.out.print("Ingrese el ID de usuario: ");
                    String id = sc.nextLine();
                    System.out.print("Ingrese el numero de cedula: ");
                    String cedula = sc.nextLine();
                    System.out.print("Ingrese los nombres completos: ");
                    String nombres = sc.nextLine();
                    System.out.print("Ingrese la direccion de domicilio: ");
                    String direccion = sc.nextLine();

                    // ABRIMOS EL TRY ANTES DE PEDIR CUALQUIER DATO NUMÉRICO
                    try {
                        System.out.print("Ingrese la edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        if (edad <= 0 || edad > 100) {
                            throw new Exception("Edad Invalida! Ingrese una edad real.");
                        }

                        if (tipoUsu.equals("1")) {
                            System.out.print("Ingrese la carrera: ");
                            String carrera = sc.nextLine();
                            System.out.print("Ingrese el semestre: ");
                            int semestre = sc.nextInt();
                            sc.nextLine();
                            if (semestre <= 0 || semestre > 10) {
                                throw new Exception("Semestre Invalido! El rango debe ser entre 1 y 10.");
                            }
                            Estudiante est = new Estudiante(carrera, semestre, id, cedula, nombres, edad, direccion);
                            biblioteca.agregarUsuario(est);
                            System.out.println("Estudiante registrado con exito!");

                        } else if (tipoUsu.equals("2")) {
                            System.out.print("Ingrese el departamento de la facultad: ");
                            String depto = sc.nextLine();
                            System.out.print("Ingrese especialidad: ");
                            String esp = sc.nextLine();
                            Docente doc = new Docente(depto, esp, id, cedula, nombres, edad, direccion);
                            biblioteca.agregarUsuario(doc);
                            System.out.println("Docente registrado con exito!");

                        } else {
                            System.out.println("Opcion de usuario no valida.");
                        }

                    } catch (java.util.InputMismatchException e) {
                        System.out.println("Error de formato: La edad y el semestre deben ser numeros enteros.");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("Excepción controlada: " + e.getMessage());
                    }
                    break;


                case 3:
                    System.out.println("\n--- PROCESAR PRESTAMO ---");
                    System.out.print("Ingrese el numero de cedula del usuario: ");
                    String cedulaPrestamo = sc.nextLine();
                    System.out.print("Ingrese el codigo unico del material: ");
                    String codigoPrestamo = sc.nextLine();
                    try {
                        System.out.print("Ingrese el anio actual del prestamo: ");
                        int anioActual = sc.nextInt();
                        sc.nextLine();
                        if (anioActual < 2026) {
                            throw new Exception("Anio Invalido! No se pueden procesar préstamos con fechas pasadas.");
                        }

                        // Buscamos usuario en la lista de biblioteca
                        Usuario usuarioEncontrado = null;
                        for (Usuario u : biblioteca.getListaUsuarios()) {
                            if (u.getCedula().equals(cedulaPrestamo)) {
                                usuarioEncontrado = u;
                                break;
                            }
                        }
                        // Buscamos material en la lista de biblioteca
                        MaterialBiblioteca materialEncontrado = null;
                        for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                            if (m.getCodigo().equals(codigoPrestamo)) {
                                materialEncontrado = m;
                                break;
                            }
                        }

                        // Validaciones existencia 
                        if (usuarioEncontrado == null) {
                            throw new Exception("Error! El usuario con la cedula ingresada no esta registrado.");
                        }
                        if (materialEncontrado == null) {
                            throw new Exception("Error! El material con el codigo ingresado no esta registrado.");
                        }

                        // Metodo de biblioteca procesa todo
                        biblioteca.prestarMaterial(usuarioEncontrado, materialEncontrado, anioActual);

                    } catch (InputMismatchException e) {
                        System.out.println("Error de formato: El anio actual debe ser un numero entero.");
                        sc.nextLine(); 
                    } catch (Exception e) {
                        System.out.println("Excepcion controlada: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("\n--- PROCESAR DEVOLUCION ---");
                    System.out.print("Ingrese el codigo unico del material a devolver: ");
                    String codigoDevolucion = sc.nextLine();
                    try {
                        System.out.print("Ingrese los dias de retraso (0 si se entrego a tiempo): ");
                        int diasRetraso = sc.nextInt();
                        sc.nextLine();
                        if (diasRetraso < 0) {
                            throw new Exception("Error! Los dias de retraso no pueden ser numeros negativos.");
                        }
                        Prestamo prestamoEncontrado = null;
                        for (Prestamo p : biblioteca.getListaPrestamos()) {
                            // Si el codigo coincide y el material de ese prestamo está marcado como NO disponible (prestado)
                            if (p.getMaterial().getCodigo().equals(codigoDevolucion) && !p.getMaterial().isDisponible()) {
                                prestamoEncontrado = p;
                                break;
                            }
                        }

                        // Si no se encuentra el registro
                        if (prestamoEncontrado == null) {
                            throw new Exception("Error! No se encontro ningún prestamo activo para el codigo de material ingresado.");
                        }
                        // Cambia el estado del material a disponible otra vez
                        prestamoEncontrado.getMaterial().setDisponible(true);

                        // Calcula la multa segun el material
                        double multa = prestamoEncontrado.getMaterial().calcularMulta(diasRetraso); 

                        System.out.println("\nDevolución procesada con exito!");
                        if (multa > 0) {
                            System.out.println("MULTA: El usuario tiene un cargo extra de: $" + multa);
                        } else {
                            System.out.println(">> Entrega a tiempo. Sin multas.");
                        }

                        //Eliminamos el prestamo de la lista
                        biblioteca.getListaPrestamos().remove(prestamoEncontrado);

                    } catch (InputMismatchException e) {
                        System.out.println("Error de formato: Los dias de retraso deben ser un numero entero.");
                        sc.nextLine(); 
                    } catch (Exception e) {
                        System.out.println("Excepcion controlada: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("\n--- INVENTARIO Y CATALOGO DE MATERIALES ---");
                    if (biblioteca.getListaMateriales().isEmpty()) {
                        System.out.println("No hay materiales registrados en el sistema.");
                    } else {
                        for (MaterialBiblioteca m : biblioteca.getListaMateriales()) {
                            m.mostrarInformacion();
                            System.out.println("|   Estado: " + (m.isDisponible() ? "Disponible" : "Prestado"));
                        }
                    }
                    break;

                case 6:
                    System.out.println("\n--- LISTA DE USUARIOS REGISTRADOS ---");
                    if (biblioteca.getListaUsuarios().isEmpty()) {
                        System.out.println("No hay usuarios registrados en el sistema.");
                    } else {
                        for (Usuario u : biblioteca.getListaUsuarios()) {
                            System.out.print("[" + u.getClass().getSimpleName() + "] ");
                            u.mostrarInformacion();
                        }
                    }
                    break;

                case 7:
                    System.out.println("Cerrando la aplicacion!");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente con un numero del 1 al 7.");
            }
        } while (opcion != 7);
        sc.close();
    }
}
    

