public class Main {
    public static void main(String[] args) {
        EmpleadoSueldoFijo juan = new EmpleadoSueldoFijo("Juan Pérez", 501, 3000.0, 4);

        juan.mostrarInformacion();

        double salarioJuan = juan.calcularSalario();
        System.out.println("Salario Total de Juan: $" + salarioJuan);
        System.out.println("-----------------------------------");

        EmpleadoPorHoras ana = new EmpleadoPorHoras("Ana Lopez", 602, 20.0, 100);


        ana.mostrarInformacion();

        double salarioAna = ana.calcularSalario();
        System.out.println("Salario Total de Ana: $" + salarioAna);
        System.out.println("-----------------------------------");

        EmpleadoSueldoFijo carlos = new EmpleadoSueldoFijo("Carlos Diaz", 503);

        carlos.mostrarInformacion();
        double salarioCarlos = carlos.calcularSalario();
        System.out.println("Salario Total de Carlos: $" + salarioCarlos);
        System.out.println("-----------------------------------");

        System.out.println("\n--- Prueba de Polimorfismo Directo ---");

        Empleado e1 = new EmpleadoPorHoras("Marta Ruiz", 700, 18.0, 80);

        e1.mostrarInformacion();
        System.out.println("Salario Polimórfico: $" + e1.calcularSalario());
    }
}