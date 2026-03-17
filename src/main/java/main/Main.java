/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main; 

import controlador.NotaEstudiantes;
import vista.Vista;

public class Main {
    public static void main(String[] args) {
        //Creamos la Vista
        Vista vista = new Vista();
        
        //Creamos el Controlador y le pasamos la vista
        NotaEstudiantes controlador = new NotaEstudiantes(vista);
        
        //Iniciamos la aplicación
        controlador.iniciar();
    }
}