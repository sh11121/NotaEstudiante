

package controlador;
import modelo.ModeloEstudiante; 
import vista.Vista;            
import java.util.ArrayList;

public class NotaEstudiantes {
    private final Vista vista;
    private final ArrayList<ModeloEstudiante> lista;

    public NotaEstudiantes(Vista vista) {
        this.vista = vista;
        this.lista = new ArrayList<>();
    }

    public void iniciar() {
        int n = vista.leerInt("¿Cuantos estudiantes registrara?: ");

        for (int i = 0; i < n; i++) {
            System.out.println("\nEstudiante " + (i + 1));
            int cod = vista.leerInt("Codigo (>21000): ");
            String nom = vista.leerString("Nombre: ");
            double nDes = vista.leerDouble("Nota Desarrollo: ");
            double nMat = vista.leerDouble("Nota Matemática: ");

            ModeloEstudiante nuevo = new ModeloEstudiante(cod, nom, nDes, nMat);
            lista.add(nuevo);
        }

        for (ModeloEstudiante e : lista) {
            vista.mostrarResultado(e.getCodigo(), e.getNombre(), e.calcularDefinitiva(), e.obtenerEstado());
        }
    }
}
