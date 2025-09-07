package ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int número = scanner . nextInt();
        if (número % 2 == 0) {
            System.out.println("El número es par. El triple: " + (número * 3));
        } else {
            System.out.println("El número es impar. El doble es: " + (número * 2));
        } 
        scanner.close(); 

    }
}