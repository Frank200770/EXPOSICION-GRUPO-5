/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectopoogrupo5;

/**
 *
 * @author panda
 */
public class Docente extends Usuario{
    private String departamento;
    private String especialidad;

    public Docente() {
    }
    
    public Docente(String departamento, String especialidad, String id, String cedula, String nombres, int edad, String direccionDomicilio) {
        super(id, cedula, nombres, edad, direccionDomicilio);
        this.departamento = departamento;
        this.especialidad = especialidad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Imprime lo común (ID, Nombre...)
        System.out.println(" | Departamento: " + departamento + " | Especialidad: " + especialidad);
    }
}
