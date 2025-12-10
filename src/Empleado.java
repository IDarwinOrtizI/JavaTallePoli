

public class Empleado {
    protected String nombre;
    protected int codigo;
    protected String tipo; // "A sueldo fijo" o "Por horas"

    public Empleado(String nombre, int codigo, String tipo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double calcularSalario() {
        return 0.0;
    }

    // Método para mostrar la información básica del empleado
    public void mostrarInformacion() {
        System.out.println("--- Información del Empleado ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Tipo: " + tipo);
    }
}