import java.util.Scanner;

public class PromedioAlumno {
    public static void main(String[] args) {

        double cal1, cal2, cal3, cal4;
        double promedio;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema de Promedio de Alumno");
        System.out.println("Programacion Estructurada");
        System.out.println("Calcula el promedio de los alumnos de redes");
        System.out.println("Soy el alumno Brian Galvez");

        System.out.print("Ingresa la calificacion 1: ");
        cal1 = scanner.nextDouble();

        System.out.print("Ingresa la calificacion 2: ");
        cal2 = scanner.nextDouble();

        System.out.print("Ingresa la calificacion 3: ");
        cal3 = scanner.nextDouble();

        System.out.print("Ingresa la calificacion 4: ");
        cal4 = scanner.nextDouble();

        promedio = (cal1 + cal2 + cal3 + cal4) / 4;

        System.out.println("Promedio: " + promedio);

        if (promedio >= 7) {
            System.out.println("Alumno APROBADO");
        } else {
            System.out.println("Alumno REPROBADO");
        }

        System.out.println("Fin del programa");

        scanner.close();
    }
}