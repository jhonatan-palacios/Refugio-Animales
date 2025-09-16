import java.util.ArrayList;
import java.util.List;

public class Perro {

    // tamaño
    public enum Tamaño {
        PEQUEÑO,
        MEDIANO,
        GRANDE
    }

    // Atributos privados
    private static int contadorId = 0;
    private int id;
    private String nombre;
    private String raza;
    private int edadMeses;
    private Tamaño tamaño;
    private boolean vacunado;
    private boolean esterilizado;
    private boolean adoptado;
    private String adoptante;

    private static List<Perro> perros = new ArrayList<>();

    // sumador id
    public Perro() {
        this.id = ++contadorId;
    }

    public Perro(String nombre, String raza, int edadMeses, Tamaño tamaño, boolean vacunado, boolean esterilizado) {
        this();
        this.nombre = nombre;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.tamaño = tamaño;
        this.vacunado = vacunado;
        this.esterilizado = esterilizado;
        this.adoptado = false;
        this.adoptante = null;
        perros.add(this); // Agrega el perro a la lista al crearlo
    }

    // Geters y seters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }
    public int getEdadMeses() { return edadMeses; }
    public void setEdadMeses(int edadMeses) { this.edadMeses = edadMeses; }
    public Tamaño getTamano() { return tamaño; }
    public void setTamano(Tamaño tamaño) { this.tamaño = tamaño; }
    public boolean isVacunado() { return vacunado; }
    public void setVacunado(boolean vacunado) { this.vacunado = vacunado; }
    public boolean isEsterilizado() { return esterilizado; }
    public void setEsterilizado(boolean esterilizado) { this.esterilizado = esterilizado; }
    public boolean isAdoptado() { return adoptado; }
    public void setAdoptado(boolean adoptado) { this.adoptado = adoptado; }
    public String getAdoptante() { return adoptante; }
    public void setAdoptante(String adoptante) { this.adoptante = adoptante; }

    // Getter estático para la lista de perros
    public static List<Perro> getListaPerros() {
        return perros;
    }

    // Métodos propios
    public void vacunar() {
        this.vacunado = true;
    }

    public void esterilizar() {
        this.esterilizado = true;
    }

    public boolean marcarAdoptado(String adoptante) {
        if (!this.adoptado) {
            this.adoptado = true;
            this.adoptante = adoptante;
            return true;
        }
        return false;
    }

    public double calcularEdadHumanaAprox() {
        return (this.edadMeses / 12.0) * 7;
    }

    public boolean aptoParaDepartamento() {
        return (this.tamaño == Tamaño.PEQUEÑO || this.tamaño == Tamaño.MEDIANO) && this.vacunado;
    }

    @Override
    public String toString() {
        String estadoAdoptado = this.adoptado ? "Adoptado por: " + this.adoptante : "Disponible";
        return String.format(
                "--- Información del Perro ---\n" +
                        "ID: %d\n" +
                        "Nombre: %s\n" +
                        "Raza: %s\n" +
                        "Edad: %d meses (%.2f años humanos aprox.)\n" +
                        "Tamaño: %s\n" +
                        "Vacunado: %s\n" +
                        "Esterilizado: %s\n" +
                        "Estado: %s\n",
                id, nombre, raza, edadMeses, calcularEdadHumanaAprox(), tamaño, vacunado, esterilizado, estadoAdoptado
        );
    }
}