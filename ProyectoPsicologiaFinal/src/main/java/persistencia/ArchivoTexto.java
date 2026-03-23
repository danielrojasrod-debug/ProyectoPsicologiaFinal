package persistencia;

import modelo.Paciente;
import java.io.*;
import java.util.ArrayList;

public class ArchivoTexto {
    private String ruta = "datos_psicologia.txt";

    public void guardar(ArrayList<Paciente> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {
            for (Paciente p : lista) {
                pw.println(p.obtenerDatosParaArchivo());
            }
            System.out.println("--- Archivo guardado exitosamente en la raíz del proyecto ---");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}