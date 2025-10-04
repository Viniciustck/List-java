package application;

import entities.Rent;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rent[] rooms = new Rent[10];

        System.out.print("How many rooms will be rented? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Rent #" + (i + 1) + ":");

            sc.nextLine(); // consumir quebra de linha pendente
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Room (0 to 9): ");
            int roomNumber = sc.nextInt();

            // Validar se o quarto está livre
            if (rooms[roomNumber] != null) {
                System.out.println("Room already taken. Try another one.");
                i--; // repetir essa iteração
                continue;
            }

            rooms[roomNumber] = new Rent(name, email);
        }

        System.out.println("\nBusy rooms:");
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i] != null) {
                System.out.println(i + ": " + rooms[i]);
            }
        }

        sc.close();
    }
}
