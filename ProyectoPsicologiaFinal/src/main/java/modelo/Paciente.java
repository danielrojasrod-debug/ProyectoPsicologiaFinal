package modelo;

public class Paciente extends Usuario { // 'extends' es la clave de la herencia
    private String diagnostico;

    public Paciente(String id, String nombre, String diagnostico) {
        super(id, nombre); // Llama al constructor del padre (Usuario)
        this.diagnostico = diagnostico;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("PACIENTE: " + nombre + " | ID: " + id + " | DX: " + diagnostico);
    }

    @Override
    public String obtenerDatosParaArchivo() {
        return id + "," + nombre + "," + diagnostico;
    }
}