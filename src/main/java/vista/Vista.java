/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package vista;
import java.util.Scanner;

public class Vista { 
    private Scanner sc = new Scanner(System.in);

    public int leerInt(String mensaje) {
        System.out.print(mensaje);
        return sc.nextInt();
    }

    public double leerDouble(String mensaje) {
        System.out.print(mensaje);
        return sc.nextDouble();
    }

    public String leerString(String mensaje) {
        System.out.print(mensaje);
        sc.nextLine(); 
        return sc.nextLine();
    }

    public void mostrarResultado(int cod, String nom, double def, String estado) {
        System.out.println("\n--- Datos Procesados ---");
        System.out.println("Codigo: " + cod + " | Nombre: " + nom);
        System.out.println("Definitiva: " + String.format("%.2f", def) + " | " + estado);
    }
}