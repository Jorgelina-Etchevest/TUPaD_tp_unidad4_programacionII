
public class Ejercicio1 {

   
    public static void main(String[] args) {
       Empleado empleado1 = new Empleado (112, "Pedro Gomez", "Gerente",1000000.0);
       Empleado empleado2 = new Empleado ("Maria Gonzales", "Secretaria");
       Empleado empleado3 = new Empleado ("Jose", "Programador");
       Empleado empleado4 = new Empleado ("Sofia", "Jefa Recursos Humanos");
       
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        
        empleado1.actualizarSalario(10.0);
        empleado2.actualizarSalario(50000);
        
        System.out.println(empleado1.toString());
        System.out.println(empleado2.toString());
        
        System.out.println(Empleado.mostrarTotalEmpleados());
        
    }
    
}
