package semana01;

public class Ejercicio02 {
    public static void main(String[] args) {

        String ciudad = " Madrid ";
        int añoNacimiento = 2006;
        double altura = 1.80;
        boolean tieneCarnet = false;

        // Impresión de todo con un formato bonito
        System.out.println("========== DATOS PERSONALES ==========");
        System.out.println("Ciudad: "+ ciudad );
        System.out.println("Año nacimiento " + añoNacimiento);
        System.out.println("Altura: " + altura + " metros ");
        System.out.println("¿Tiene carnet? por ahora : " + tieneCarnet );

        //Extra: Cálculo de edad approx.
        int edadAprox = 2026 - añoNacimiento;
        System.out.println("Edad aproximada: " + edadAprox);
    }
}