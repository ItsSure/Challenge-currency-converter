package main.java.conversor;

import java.util.List;
import java.util.Scanner;

public class Conversor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Currency> currencies = CurrencyLoader.loadFromJson("Utils/currency.json");
        ConvertirDivisas convertirDivisas = new ConvertirDivisas();

        System.out.print("Bienvenido al Conversor de Divisas!\n");
        System.out.print("Introduce tu API Key: ");
        String apiKey = sc.nextLine();

        if (apiKey.isEmpty()) {
            System.out.println("Error: Debes ingresar una API Key.");
            sc.close();
            return;
        } else {
            System.out.println("API Key " + apiKey + " ingresada correctamente.");
        }

        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Listar divisas");
            System.out.println("2. Convertir");
            System.out.println("3. Cambiar API Key");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: Debes ingresar un número del 1 al 4.");
                sc.next();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Listando divisas...");
                    for (Currency c : currencies) {
                        System.out.println(c);
                    }
                    break;

                case 2:
                    System.out.println("\n=== CONVERSIÓN ===");
                    System.out.println("Introduce divisa de origen (ej: USD): ");
                    String from;
                    while (true) {
                        from = sc.nextLine().trim().toUpperCase();
                        if (from.length() != 3) {
                            System.out.print("Error: El código debe tener 3 letras. Ingresa de nuevo: ");
                        } else if (!currencies.contains(new Currency(from, "", ""))) {
                            System.out.print("Error: Divisa no válida. Ingresa de nuevo: ");
                        }

                        else {
                            break;
                        }
                    }

                    System.out.println("Introduce divisa de destino (ej: EUR): ");
                    String to;
                    while (true) {
                        to = sc.nextLine().trim().toUpperCase();
                        if (to.length() != 3) {
                            System.out.print("Error: El código debe tener 3 letras. Ingresa de nuevo: ");
                        } else if (!currencies.contains(new Currency(to, "", ""))) {
                            System.out.print("Error: Divisa no válida. Ingresa de nuevo: ");
                        } else if (to.equals(from)) {
                            System.out.print(
                                    "Error: La divisa destino debe ser diferente a la origen. Ingresa de nuevo: ");
                        } else {
                            break;
                        }
                    }

                    System.out.println("Introduce cantidad: ");
                    int amount;
                    while (true) {
                        if (sc.hasNextInt()) {
                            amount = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Error: Debes ingresar un numero entero.");
                            sc.next();
                        }
                    }

                    ExchangeRateResponse response = convertirDivisas.convert(apiKey, from, to, amount);
                    System.out.println(amount + " " + from + " son " + response.conversion_result() + " " + to);
                    break;

                case 3:
                    System.out.print("Introduce la nueva API Key: ");
                    apiKey = sc.nextLine();
                    System.out.println("API Key cambiada con éxito. " + apiKey);
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Error: opción inválida. Introduce un numero del 1 al 4.");
            }
        }
        sc.close();
    }
}
