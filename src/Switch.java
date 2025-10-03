import java.util.Scanner;

public class TabladeMultiplicar {
    public static void main(String[] args) {
        String storedUser = "J12";
        String storedPass = "123456";

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su Usuario: ");
        String usuario = sc.nextLine();

        if (usuario.equals(storedUser)) {
            while (true) {
                System.out.print("Ingrese su Password: ");
                String password = sc.nextLine();

                if (password.equals(storedPass)) {
                    System.out.println("Contraseña correcta. Acceso concedido.");
                    break;
                } else {
                    System.out.println("Contraseña incorrecta. Intente de nuevo.");
                }
            }

            int opcion = 0;

            while (opcion != 4) {
                System.out.println("\n--- MENÚ ---");
                System.out.println("1. IF - Verificar si número es par o impar");
                System.out.println("2. WHILE - Contar hasta un número");
                System.out.println("3. FOR - Mostrar tabla de multiplicar");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        // IF
                        System.out.print("Ingrese un número: ");
                        int numero = sc.nextInt();
                        if (numero % 2 == 0) {
                            System.out.println("El número es PAR.");
                        } else {
                            System.out.println("El número es IMPAR.");
                        }
                        break;

                    case 2:
                        // WHILE
                        System.out.print("Ingrese un número positivo: ");
                        int limite = sc.nextInt();
                        int contador = 1;
                        while (contador <= limite) {
                            System.out.println("Contando: " + contador);
                            contador++;
                        }
                        break;

                    case 3:
                        // FOR
                        System.out.print("Ingrese un número para su tabla de multiplicar: ");
                        int n = sc.nextInt();
                        for (int i = 1; i <= 10; i++) {
                            System.out.printf("%d x %2d = %d%n", n, i, n * i);
                        }
                        break;

                    case 4:
                        System.out.println("Saliendo del programa. ¡Hasta luego!");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            }

        } else {
            System.out.println("El usuario no es correcto.");
        }

        sc.close();
    }
}
