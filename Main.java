import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        System.out.println("Podaj swoje imię: ");
        String imie = scanner.nextLine();
        
        System.out.println("Witaj, " + imie + "!");
    }
}

