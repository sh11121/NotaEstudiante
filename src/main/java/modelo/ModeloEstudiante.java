/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modelo;

public class ModeloEstudiante { 
    private final int codigo;
    private final String nombre;
    private final double notaDesarrollo;
    private final double notaMatematica;

    public ModeloEstudiante(int codigo, String nombre, double nDes, double nMat) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = nDes;
        this.notaMatematica = nMat;
    }

    public double calcularDefinitiva() {
        return (notaDesarrollo * 0.60) + (notaMatematica * 0.40);
    }

    public String obtenerEstado() {
        return (calcularDefinitiva() < 3.5) ? "NO APRUEBA" : "SI APRUEBA";
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
}
