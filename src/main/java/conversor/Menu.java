package main.java.conversor;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private Menu() {
        throw new IllegalStateException("Utility class");
    }

    public static void bienvenida() {
        System.out.print("Bienvenido al Conversor de Divisas!\n");
        System.out.print("Introduce tu API Key: ");
    }

    public static void menuPrincipal() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Listar divisas");
        System.out.println("2. Convertir");
        System.out.println("3. Cambiar API Key");
        System.out.println("4. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    public static void listarDivisas(List<Currency> currencies) {
        System.out.println("\nListado de divisas:");
        for (Currency currency : currencies) {
            System.out.println(currency);
        }
    }

    public static boolean verificarApiKey(ConvertirDivisas convertirDivisas, String apiKey) {
        try {
            // Intentar una conversión simple para verificar la API Key
            ExchangeRateResponse testResponse = convertirDivisas.convert(apiKey, "USD", "EUR", 1);
            return testResponse.isSuccess();
        } catch (Exception e) {
            return false;
        }
    }

    public static String pedirNuevaApiKey(Scanner sc, ConvertirDivisas convertirDivisas) {
        while (true) {
            System.out.print("\nIntroduce una nueva API Key (o presiona Enter para cancelar): ");
            String nuevaApiKey = sc.nextLine().trim();

            if (nuevaApiKey.isEmpty()) {
                return null;
            }

            if (verificarApiKey(convertirDivisas, nuevaApiKey)) {
                System.out.println("✅ API Key válida.");
                return nuevaApiKey;
            } else {
                System.out.println("❌ API Key inválida. Intenta de nuevo.");
            }
        }
    }
}
