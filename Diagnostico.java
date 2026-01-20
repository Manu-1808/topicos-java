import javax.swing.JOptionPane;
public class Diagnostico {


    private String nombre;
    private byte id;
    private int horasTrabajadas;
    private final byte primerasHoras=35;
    private final byte horasNormal=70;

    public Diagnostico(String nombre, byte id, int horasTrabajadas){
        this.horasTrabajadas=horasTrabajadas;
        this.id=id;
        this.nombre=nombre;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public byte getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    public void setId(byte id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int calcularSueldoBruto(int horasTrabajadas){
        int sueldoBruto;
        if(horasTrabajadas<=40){
            sueldoBruto=horasTrabajadas*primerasHoras;
        }else{
            int horasAdd=horasTrabajadas-40;
            sueldoBruto=(40*primerasHoras)+(horasAdd*horasNormal);
        }

        return sueldoBruto;
    }

    private float calcularIsr(int horasTrabajadas){
        float isr;
        if(calcularSueldoBruto(horasTrabajadas)>1000){
            isr=calcularSueldoBruto(horasTrabajadas)*0.10f;
        }else{
            isr=calcularSueldoBruto(horasTrabajadas)*0.17f;
        }

        return isr;
    }

    private float calcularSueldoNeto(){
        float sueldoNeto=calcularSueldoBruto(horasTrabajadas)-calcularIsr(horasTrabajadas);
        return sueldoNeto;
    }

    public static void main (String [] args){
        
        String nombre= JOptionPane.showInputDialog("Ingrese el nombre del empleado");
        byte id=Byte.parseByte(JOptionPane.showInputDialog("Ingrese el ID del empleado"));
        int horas=Integer.parseInt(JOptionPane.showInputDialog("Ingrese las Horas trabajadas"));

        Diagnostico d=new Diagnostico(nombre, id, horas);

        JOptionPane.showMessageDialog(null, "Nombre: "+ nombre+ "\nID: "+id+"\nHoras Trabajadas: "+horas+ "\nSueldo Bruto: "+d.calcularSueldoBruto(horas)+"\nISR: "+
        d.calcularIsr(horas)+"\nSueldo Neto de esta semana: "+d.calcularSueldoNeto());

    }
}
