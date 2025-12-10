public class EmpleadoPorHoras extends Empleado {
    public double pagoPorHora;
    public int horasTrabajadas;

    public EmpleadoPorHoras(String nombre, int codigo, double pagoPorHora, int horasTrabajadas) {
        super(nombre, codigo, "Horas");
        this.pagoPorHora = pagoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSalario() {
        return pagoPorHora * horasTrabajadas;
    }
}