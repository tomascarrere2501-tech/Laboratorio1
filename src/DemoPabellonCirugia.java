import java.util.Scanner;
public class DemoPabellonCirugia {

    public void procesa() {
        Scanner sc = new Scanner(System.in);
        PabellonCirugia[] salas = new PabellonCirugia[6];

        for (int i = 0; i < salas.length; i++) {
            System.out.println("Pabellon " + (i + 1));

            int numero;
            do {
                System.out.print("Ingrese numero: ");
                numero = sc.nextInt();
            } while (numero <= 0);

            String especialidad;
            do {
                System.out.print("Ingrese especialidad: ");
                especialidad = sc.nextLine();
            } while (especialidad.isEmpty());

            salas[i] = new PabellonCirugia(numero, especialidad);
        }

        for (int i = 0; i < salas.length; i += 2) {
            salas[i].setEstado(Estado.OCUPADO);
        }

        System.out.println("\n-Pabellones-");
        for (int i = 0; i < salas.length; i++) {
            System.out.println("Posicion " + i + ": " + salas[i]);
        }

        System.out.println("\n--- Pabellones iguales ---");
        boolean ai = false;

        for (int i = 0; i < salas.length; i++) {
            for (int j = i + 1; j < salas.length; j++) {
                if (salas[i].equals(salas[j])) {
                    System.out.println("Iguales en posiciones: " + i + " y " + j);
                    ai = true;
                }
            }
        }

        if (!ai) {
            System.out.println("No hay pabellones iguales");
        }
    }

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }
}