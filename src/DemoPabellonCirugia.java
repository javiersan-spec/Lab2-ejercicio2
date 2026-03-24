import java.util.ArrayList;
import java.util.Scanner;

public class DemoPabellonCirugia {
    private ArrayList<PabellonCirugia> listaPabellones;
    public DemoPabellonCirugia() {
        listaPabellones = new ArrayList<>();
    }
    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }
    public void procesa() {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Registro de Pabellones :)");

        for (int i = 0; i < 6; i++) {
            int numero = -1;
            String especialidad = "";

            System.out.println("\nDatos para el Pabellón en la posición " + i);

            while (numero <= 0) {
                System.out.print("Ingrese número del pabellón (mayor a 0): ");
                if (teclado.hasNextInt()) {
                    numero = teclado.nextInt();
                    if (numero <= 0) System.out.println("Error: El número debe ser mayor a 0.");
                } else {
                    System.out.println("Error: Por favor ingrese un valor numérico.");
                    teclado.next();
                }
            }
            teclado.nextLine();

            while (especialidad.trim().isEmpty()) {
                System.out.print("Ingrese especialidad (Ej: Cardiología): ");
                especialidad = teclado.nextLine();
                if (especialidad.trim().isEmpty()) System.out.println("Error: La especialidad no puede estar vacía.");
            }

            PabellonCirugia nuevoPabellon = new PabellonCirugia(numero, especialidad);
            listaPabellones.add(nuevoPabellon);
        }

        for (int i = 0; i < listaPabellones.size(); i++) {
            if (i % 2 == 0) {
                listaPabellones.get(i).setEstado(Estado.OCUPADO);
            }
        }

        System.out.println("\n--- LISTADO FINAL DE PABELLONES ---");
        for (int i = 0; i < listaPabellones.size(); i++) {
            System.out.println("Posición [" + i + "]: " + listaPabellones.get(i).toString());
        }

        System.out.println("\n--- REVISIÓN DE PABELLONES IGUALES ---");
        boolean hayIguales = false;

        for (int i = 0; i < listaPabellones.size() - 1; i++) {
            for (int j = i + 1; j < listaPabellones.size(); j++) {
                if (listaPabellones.get(i).equals(listaPabellones.get(j))) {
                    System.out.println("Los pabellones en las posiciones [" + i + "] y [" + j + "] son IGUALES (Número: " + listaPabellones.get(i).getNumero() + ").");
                    hayIguales = true;
                }
            }
        }

        if (!hayIguales) {
            System.out.println("No se detectaron pabellones con números duplicados.");
        }

        teclado.close();
    }
}
