package vista;

import modelo.Paciente;
import persistencia.ArchivoTexto;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Paciente> lista = new ArrayList<>();
        lista.add(new Paciente("101", "Carlos Perez", "Ansiedad"));
        
        System.out.println("--- Mostrando Datos ---");
        for (Paciente p : lista) {
            p.mostrarDetalles();
        }

        ArchivoTexto at = new ArchivoTexto();
        at.guardar(lista);
    }
}