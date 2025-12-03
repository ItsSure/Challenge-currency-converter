package main.java.conversor;

import java.util.List;
import java.util.Scanner;

public class Conversor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Currency> currencies = CurrencyLoader.loadFromJson("Utils/currency.json");
        ConvertirDivisas convertirDivisas = new ConvertirDivisas();

        Menu.bienvenida();
        String apiKey = sc.nextLine();

        if (apiKey.isEmpty()) {
            System.out.println("Error: Debes ingresar una API Key.");
            sc.close();
            return;
        }

        // Verificar la API Key inicial
        if (!Menu.verificarApiKey(convertirDivisas, apiKey)) {
            System.out.println("\nLa API Key ingresada no es válida.");
            apiKey = Menu.pedirNuevaApiKey(sc, convertirDivisas);
            if (apiKey == null) {
                System.out.println("No se ingresó una API Key válida. Saliendo...");
                sc.close();
                return;
            }
        } else {
            System.out.println("API Key ingresada correctamente.");
        }

        int opcion = 0;

        while (opcion != 4) {
            Menu.menuPrincipal();

            if (!sc.hasNextInt()) {
                System.out.println("Error: Debes ingresar un número del 1 al 4.");
                sc.next();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Menu.listarDivisas(currencies);
                    break;

                case 2:
                    System.out.println("\n=== CONVERSIÓN ===");
                    if (!Menu.verificarApiKey(convertirDivisas, apiKey)) {
                        System.out.println("Tu API Key ya no es válida.");
                        String nuevaApiKey = Menu.pedirNuevaApiKey(sc, convertirDivisas);
                        if (nuevaApiKey != null) {
                            apiKey = nuevaApiKey;
                        } else {
                            continue; // Volver al menú
                        }
                    }

                    System.out.println("Introduce divisa de origen (ej: USD): ");
                    String from;
                    while (true) {
                        from = sc.nextLine().trim().toUpperCase();
                        if (from.length() != 3) {
                            System.out.print("Error: El código debe tener 3 letras. Ingresa de nuevo: ");
                        } else if (!currencies.contains(new Currency(from, "", ""))) {
                            System.out.print("Error: Divisa no válida. Ingresa de nuevo: ");
                        } else {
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

                    try {
                        ExchangeRateResponse response = convertirDivisas.convert(apiKey, from, to, amount);
                        System.out.printf("\n✅ %.2f %s son %.2f %s\n",
                                (double) amount,
                                from,
                                response.getConversionResult(),
                                to);
                    } catch (RuntimeException e) {
                        System.out.println("\n❌ Error: " + e.getMessage());
                        if (e.getMessage() != null && e.getMessage().contains("API Key inválida")) {
                            System.out.println("\n¿Deseas ingresar una nueva API Key? (s/n): ");
                            String respuesta = sc.nextLine().trim().toLowerCase();
                            if (respuesta.equals("s") || respuesta.equals("si")) {
                                String nuevaApiKey = Menu.pedirNuevaApiKey(sc, convertirDivisas);
                                if (nuevaApiKey != null) {
                                    apiKey = nuevaApiKey;
                                }
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.print("Introduce la nueva API Key: ");
                    String apiKeyTemp = sc.nextLine();
                    if (Menu.verificarApiKey(convertirDivisas, apiKeyTemp)) {
                        System.out.println("✅ API Key cambiada con éxito por: " + apiKeyTemp + ".");
                        apiKey = apiKeyTemp;
                    } else {
                        System.out
                                .println("❌ API Key inválida. se mantendra la actual: " + apiKey
                                        + ". Intenta de nuevo.");
                    }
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
