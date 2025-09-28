
public class Empleado {
    
    private static final double SALARIO_BASE = 300000.0;
    
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados=0;
    private static int idAutomatico = 100;
    
    //Constructores

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
    public Empleado(String nombre, String puesto){
        this.id = ++idAutomatico;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = SALARIO_BASE;
        totalEmpleados++;
    }
    
    //Getter and setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public static int getTotalEmpleados() {
        return totalEmpleados;
    }

    public static void setTotalEmpleados(int totalEmpleados) {
        Empleado.totalEmpleados = totalEmpleados;
    }

    public static int getIdAutomatico() {
        return idAutomatico;
    }

    public static void setIdAutomatico(int idAutomatico) {
        Empleado.idAutomatico = idAutomatico;
    }
    
    //Métodos
    public void actualizarSalario (double porcentaje){
        this.salario += this.salario * (porcentaje/100);
    }
    
    public void actualizarSalario (int monto){
        this.salario += monto;        
    }
    
    public static int mostrarTotalEmpleados(){
        return totalEmpleados;
    }

    @Override
    public String toString() {
        return "id del Empleado: " + id 
                + "| Nombre: " + nombre 
                + "| Puesto que ocupa: " + puesto 
                + "| Salario: " + String.format("%.2f", salario);
    }
    
    
    
}
