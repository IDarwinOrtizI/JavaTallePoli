public class EmpleadoSueldoFijo extends Empleado {
    private double sueldoBase;
    private int mesesTrabajados;

    // Sobrecarga de Constructor 1
    public EmpleadoSueldoFijo(String nombre, int codigo, double sueldoBase, int mesesTrabajados) {
        super(nombre, codigo, "A sueldo fijo");
        this.sueldoBase = sueldoBase;
        this.mesesTrabajados = mesesTrabajados;
    }

    // Sobrecarga de Constructor 2
    public EmpleadoSueldoFijo(String nombre, int codigo) {
        super(nombre, codigo, "A sueldo fijo");
        this.sueldoBase = 1200.0;
        this.mesesTrabajados = 1;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public int getMesesTrabajados() {
        return mesesTrabajados;
    }

    public void setMesesTrabajados(int mesesTrabajados) {
        this.mesesTrabajados = mesesTrabajados;
    }

    // Sobreescritura (Polimorfismo) del método calcularSalario()
    @Override
    public double calcularSalario() {
        return sueldoBase * mesesTrabajados;
    }
}