import java.util.Scanner;

public class Main {

    public static String getRomanNumeral(long num) {
        long[] values = {
                1000, 900, 500, 400,
                100, 90, 50, 40,
                10, 9, 5, 4, 1
        };

        String[] symbols = {
                "M", "CM", "D", "CD",
                "C", "XC", "L", "XL",
                "X", "IX", "V", "IV", "I"
        };

        StringBuilder romanResult = new StringBuilder();
        long remainingValue = num;

        for (int i = 0; i < values.length; i++) {
            while (remainingValue >= values[i]) {
                romanResult.append(symbols[i]);
                remainingValue -= values[i];
            }
        }

        return romanResult.toString();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        String input = scanner.nextLine().trim();

        // Validar que solo tenga números
        if (!input.matches("\\d+")) {
            System.err.println("Error: Debes ingresar un número entero positivo válido.");
            return;
        }

        long decimalNumber;

        try {
            decimalNumber = Long.parseLong(input);
        } catch (NumberFormatException e) {
            System.err.println("Error: Número demasiado grande para procesar.");
            return;
        }

        // Validaciones de rango
        if (decimalNumber < 1) {
            System.err.println("Error: Número inválido. Debe ser positivo.");
            return;
        }

        if (decimalNumber > 3_999_999) {
            System.err.println("Error: Número demasiado grande para conversión romana (Max: 3,999,999).");
            return;
        }

        String binaryValue = Long.toBinaryString(decimalNumber);
        String hexValue = Long.toHexString(decimalNumber).toUpperCase();
        String romanValue = getRomanNumeral(decimalNumber);

        System.out.println("\n--- Results for [" + decimalNumber + "] ---");
        System.out.println(" > Binary: " + binaryValue);
        System.out.println(" > Hexadecimal: " + hexValue);
        System.out.println(" > Roman: " + romanValue);
    }
}