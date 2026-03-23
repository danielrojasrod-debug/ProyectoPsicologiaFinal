package modelo;

// Aquí es donde colocas 'abstract' para cumplir el requisito 
public abstract class Usuario implements Gestionable {
    protected String id;
    protected String nombre;

    // Este es el constructor para que Paciente pueda usar estos datos
    public Usuario(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
}