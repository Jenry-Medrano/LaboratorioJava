import java.util.Scanner;
import java.util.Random;

public class LaboratorioJava {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: calculadora(); break;
                case 2: validarContrasena(); break;
                case 3: numerosPrimos(); break;
                case 4: sumaNumerosPares(); break;
                case 5: conversionTemperatura(); break;
                case 6: contadorVocales(); break;
                case 7: calculoFactorial(); break;
                case 8: juegoAdivinanza(); break;
                case 9: pasoPorReferencia(); break;
                case 10: tablaMultiplicar(); break;
                case 0: System.out.println("Saliendo del programa..."); break;
                default: System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    // Muestra el menú principal del programa
    public static void mostrarMenu() {
        System.out.println("\nMENÚ PRINCIPAL");
        System.out.println("1. Calculadora básica");
        System.out.println("2. Validación de contraseña");
        System.out.println("3. Número primo");
        System.out.println("4. Suma de números pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Paso por referencia");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
    }

    // Lee un número entero validando errores
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Debe ingresar un número entero válido.");
            }
        }
    }

    // Lee un número decimal validando errores
    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }

    // Ejecuta las operaciones básicas de una calculadora
    public static void calculadora() {

        double a = leerDouble("Ingrese primer número: ");
        double b = leerDouble("Ingrese segundo número: ");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        int opcion = leerEntero("Seleccione operación: ");

        switch (opcion) {
            case 1: System.out.println("Resultado: " + suma(a,b)); break;
            case 2: System.out.println("Resultado: " + resta(a,b)); break;
            case 3: System.out.println("Resultado: " + multiplicacion(a,b)); break;
            case 4:
                if (b != 0)
                    System.out.println("Resultado: " + division(a,b));
                else
                    System.out.println("No se puede dividir entre cero.");
                break;
            default: System.out.println("Opción inválida.");
        }
    }

    public static double suma(double a, double b) { return a + b; }
    public static double resta(double a, double b) { return a - b; }
    public static double multiplicacion(double a, double b) { return a * b; }
    public static double division(double a, double b) { return a / b; }

    // Solicita contraseña hasta que sea correcta
    public static void validarContrasena() {

        String clave;

        do {
            System.out.print("Ingrese la contraseña: ");
            clave = scanner.nextLine();
        } while (!clave.equals("1234"));

        System.out.println("Acceso concedido.");
    }

    // Determina si un número es primo
    public static void numerosPrimos() {

        int numero = leerEntero("Ingrese un número: ");

        if (esPrimo(numero))
            System.out.println("Es primo.");
        else
            System.out.println("No es primo.");
    }

    public static boolean esPrimo(int n) {

        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0)
                return false;

        return true;
    }

    // Suma los números pares ingresados hasta que se ingrese 0
    public static void sumaNumerosPares() {

        int suma = 0;
        int numero;

        while (true) {

            numero = leerEntero("Ingrese número (0 para salir): ");

            if (numero == 0)
                break;

            if (numero % 2 == 0)
                suma += numero;
        }

        System.out.println("Suma de pares: " + suma);
    }

    // Permite convertir temperaturas
    public static void conversionTemperatura() {

        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEntero("Seleccione opción: ");
        double temp = leerDouble("Ingrese temperatura: ");

        if (opcion == 1)
            System.out.println("Resultado: " + celsiusAFahrenheit(temp));
        else if (opcion == 2)
            System.out.println("Resultado: " + fahrenheitACelsius(temp));
        else
            System.out.println("Opción inválida.");
    }

    public static double celsiusAFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitACelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    // Cuenta las vocales en una cadena
    public static void contadorVocales() {

        System.out.print("Ingrese texto: ");
        String texto = scanner.nextLine();

        System.out.println("Cantidad de vocales: " + contarVocales(texto));
    }

    public static int contarVocales(String texto) {

        int contador = 0;
        texto = texto.toLowerCase();

        for (int i = 0; i < texto.length(); i++) {

            char c = texto.charAt(i);

            if ("aeiou".indexOf(c) != -1)
                contador++;
        }

        return contador;
    }

    // Calcula el factorial de un número
    public static void calculoFactorial() {

        int numero = leerEntero("Ingrese número: ");

        if (numero < 0) {
            System.out.println("No se permiten números negativos.");
            return;
        }

        System.out.println("Factorial: " + factorial(numero));
    }

    public static long factorial(int n) {

        long resultado = 1;

        for (int i = 1; i <= n; i++)
            resultado *= i;

        return resultado;
    }

    // Juego para adivinar un número aleatorio
    public static void juegoAdivinanza() {

        Random random = new Random();
        int numero = random.nextInt(100) + 1;
        int intento;

        do {

            intento = leerEntero("Adivine el número (1-100): ");

            if (intento < numero)
                System.out.println("El número es mayor.");
            else if (intento > numero)
                System.out.println("El número es menor.");

        } while (intento != numero);

        System.out.println("Correcto.");
    }

    // Clase auxiliar para simular paso por referencia
    static class Numero {
        int valor;
        Numero(int valor) {
            this.valor = valor;
        }
    }

    // Demuestra intercambio de valores
    public static void pasoPorReferencia() {

        Numero a = new Numero(5);
        Numero b = new Numero(10);

        System.out.println("Antes: a = " + a.valor + ", b = " + b.valor);

        intercambiar(a, b);

        System.out.println("Después: a = " + a.valor + ", b = " + b.valor);
    }

    public static void intercambiar(Numero x, Numero y) {

        int temp = x.valor;
        x.valor = y.valor;
        y.valor = temp;
    }

    // Genera la tabla de multiplicar de un número
    public static void tablaMultiplicar() {

        int numero = leerEntero("Ingrese número: ");
        generarTabla(numero);
    }

    public static void generarTabla(int numero) {

        for (int i = 1; i <= 10; i++)
            System.out.println(numero + " x " + i + " = " + (numero * i));
    }
}
