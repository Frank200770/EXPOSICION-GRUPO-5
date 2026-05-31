/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Estudiante extends Usuario{
    private String carrera;
    private int semestre;

    public Estudiante() {
    }

    public Estudiante(String carrera, int semestre, String id, String cedula, String nombres, int edad, String direccionDomicilio) {
        super(id, cedula, nombres, edad, direccionDomicilio);
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    
    @Override public void mostrarInformacion() {
    super.mostrarInformacion(); 
    System.out.println(" | Carrera: " + carrera + " | Semestre: " + semestre);
    }
}
