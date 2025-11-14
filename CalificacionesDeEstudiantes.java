import java.util.Scanner;
import java.util.Locale;

public class CalificacionesDeEstudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int estudiantes = 5;
        final int evaluaciones = 4;
        final double NOTA_MIN = 0.0;
        final double NOTA_MAX = 5.0;
        final double NOTA_APROB = 3.0;

        String[] nombres = new String[estudiantes];
        double[][] notas = new double[estudiantes][evaluaciones];

        System.out.println("=== INGRESO DE NOTAS ===");
        for (int i = 0; i < estudiantes; i++) {
            System.out.print("Ingrese el nombre del estudiante " + (i + 1) + ": ");
            nombres[i] = sc.nextLine().trim();

            if (nombres[i].isEmpty()) {
                // Nombre por defecto si dejan vacío
                nombres[i] = "Estudiante " + (i + 1);
            }

            for (int j = 0; j < evaluaciones; j++) {
                double nota;
                while (true) {
                    System.out.print("Ingrese la nota del estudiante " + nombres[i] + " en evaluación " + (j + 1) + " (" + NOTA_MIN + "-" + NOTA_MAX + "): " + "ejemplo 4,0: ");
                    if (!sc.hasNextDouble()) {
                        System.out.println("Entrada inválida. Ingrese un número (por ejemplo 4,0).\n");
                        sc.next(); 
                        continue;
                    }
                    nota = sc.nextDouble();
                    sc.nextLine(); 

                    if (nota < NOTA_MIN || nota > NOTA_MAX) {
                        System.out.println("La nota debe estar entre " + NOTA_MIN + " y " + NOTA_MAX + ". Intente de nuevo.\n");
                        continue;
                    }
                    break;
                }
                notas[i][j] = nota;
            }
        }

        // Promedio por estudiante
        double[] promedioEstudiantes = new double[estudiantes];
        for (int i = 0; i < estudiantes; i++) {
            double suma = 0.0;
            for (int j = 0; j < evaluaciones; j++) {
                suma += notas[i][j];
            }
            promedioEstudiantes[i] = suma / evaluaciones;
        }

        // Promedio por evaluación
        double[] promedioEvaluaciones = new double[evaluaciones];
        for (int j = 0; j < evaluaciones; j++) {
            double suma = 0.0;
            for (int i = 0; i < estudiantes; i++) {
                suma += notas[i][j];
            }
            promedioEvaluaciones[j] = suma / estudiantes;
        }

        // Mejor promedio
        int idxMejor = 0;
        for (int i = 1; i < estudiantes; i++) {
            if (promedioEstudiantes[i] > promedioEstudiantes[idxMejor]) {
                idxMejor = i;
            }
        }

        // Mostrar resultados
        System.out.println();
        System.out.println("=== PROMEDIO POR ESTUDIANTE ===");
        for (int i = 0; i < estudiantes; i++) {
            System.out.printf(Locale.US, "%s → %.2f%n", nombres[i], promedioEstudiantes[i]);
        }

        System.out.println();
        System.out.println("=== PROMEDIO POR EVALUACIÓN ===");
        for (int j = 0; j < evaluaciones; j++) {
            System.out.printf(Locale.US, "Evaluación %d → %.2f%n", j + 1, promedioEvaluaciones[j]);
        }

        System.out.println();
        System.out.println("=== MEJOR PROMEDIO ===");
        System.out.printf(Locale.US, "La estudiante con mejor promedio es: %s (%.2f)%n", nombres[idxMejor], promedioEstudiantes[idxMejor]);

        System.out.println();
        System.out.println("=== RESULTADOS FINALES ===");
        String separador = "---------------------------------------------------------------";
        System.out.println(separador);
        System.out.printf("| %-12s | %-5s | %-5s | %-5s | %-5s | %-8s |%n", "Estudiante", "Eval1", "Eval2", "Eval3", "Eval4", "Estado");
        System.out.println(separador);
        for (int i = 0; i < estudiantes; i++) {
            String estado = promedioEstudiantes[i] >= NOTA_APROB ? "Aprobado" : "Reprobado";
            System.out.printf(Locale.US, "| %-12s | %5.2f | %5.2f | %5.2f | %5.2f | %-8s |%n",
                    nombres[i], notas[i][0], notas[i][1], notas[i][2], notas[i][3], estado);
        }
        System.out.println(separador);

        sc.close();
    }
}
