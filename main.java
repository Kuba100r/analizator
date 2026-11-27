import java.io.File;    
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import javax.print.attribute.SetOfIntegerSyntax;
import java.util.List;
import java.util.Collections;

// Kolory do konsoli

public class ConsoleColors {

    public static final String RESET = "\033[0m";           // Text Reset
    public static final String RED = "\033[0;31m";          // RED
    public static final String GREEN = "\033[0;32m";        // GREEN
    public static final String YELLOW = "\033[0;33m";       // YELLOW
    public static final String BLUE = "\033[0;34m";         // BLUE
    public static final String PURPLE = "\033[0;35m";       // PURPLE
    public static final String CYAN = "\033[0;36m";         // CYAN
    public static final String WHITE = "\033[0;37m";        // WHITE
    public static final String ORANGE = "\033[38;5;208m";   // ORANGE
    public static final String LIGHT_GRAY = "\033[1;37m";   // LIGHT_GRAY
    public static final String GRAY = "\033[0;37m";         // GRAY
    public static final String DARK_GRAY = "\033[1;30m";    // DARK_GRAY
    public static final String BLACK = "\033[0;30m";        // BLACK

}

// Lokalne ustawienia programu

public class Settings {

    public static double alpha = 0.4;
    public static int height = 13;
    
}

// Obliczanie prognozowanej wartości

static int calculatePossibleCars(ArrayList<Integer> array) {

    double possibleRegisteredCars = array.get(0);
    
    for (int i = 1; i < array.size(); i++) {
        possibleRegisteredCars = Settings.alpha * array.get(i) + (1 - Settings.alpha) * possibleRegisteredCars;
    }

    System.out.println(ConsoleColors.WHITE + "Prognozowana ilość zarejestrowanych samochów ~" + Math.round(possibleRegisteredCars));
    return (int)  Math.round(possibleRegisteredCars);

}

// Tworzenie pojedyńczej lini w wykresie

static String createLine(ArrayList<Integer> array, Integer Value, Integer scale) {

    String line = String.format("[%5d]  ", Value);

    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= Value) {
            line += "█";
        }
        else if (array.get(i) >= Value - scale) {
            line += "▒";
        }
        else {
            line += " ";
        }
    }

    return line;

}

// Generowanie całego wykresu

static void createGraph(ArrayList<Integer> array) {

    int highestValue = Collections.max(array);
    int scale = highestValue / Settings.height;

    for (int i = Settings.height; i >= 1; i--) {
        String color = ConsoleColors.BLUE;
        if (i >= (Settings.height - Math.round((Settings.height * 0.2)))) {
            color = ConsoleColors.RED;
        }
        else if (i >= (Settings.height - Math.round((Settings.height * 0.4)))) {
            color = ConsoleColors.ORANGE;
        }
        else if (i >= (Settings.height - Math.round((Settings.height * 0.6)))) {
            color = ConsoleColors.YELLOW;
        }
        else if (i >= (Settings.height - Math.round((Settings.height * 0.8)))) {
            color = ConsoleColors.GREEN;
        }

        System.out.println(color + createLine(array, (i * scale), scale));
    }

}

// Menu od ustawień

static void settingsMenu() {

    Scanner scan = new Scanner(System.in);
    String op = " ";

    while (!op.equals("q")) {
        
        System.out.println(ConsoleColors.PURPLE + "(Opcja)" + ConsoleColors.BLUE + " - (Przyjmowane wartości) (Obecna Wartość)");
        System.out.println(ConsoleColors.RED + "a" + ConsoleColors.RESET + " - Alpha (0.1 <-> 0.8) (" + ConsoleColors.GREEN + Settings.alpha + ConsoleColors.RESET + ")");
        System.out.println(ConsoleColors.RED + "h" + ConsoleColors.RESET + " - Wysokość (3 <-> 5000) (" + ConsoleColors.GREEN + Settings.height + ConsoleColors.RESET + ")");
        System.out.println(ConsoleColors.RED + "q" + ConsoleColors.RESET + " - powrót");
        op = scan.nextLine();

        switch (op) {
            case "a":
                Scanner alphaScanner = new Scanner(System.in);
                double newAlpha = Double.parseDouble(alphaScanner.nextLine()); 
                Settings.alpha = newAlpha;
                System.out.println("Alpha zmieniona na " + ConsoleColors.GREEN + newAlpha);
                break;
            case "h":
                Scanner heightScanner = new Scanner(System.in);
                int newHeight = Integer.parseInt(heightScanner.nextLine()); 
                Settings.height = newHeight;
                System.out.println("Wysokość zmieniona na " + ConsoleColors.GREEN + newHeight);
                break;
            default:
                break;
        }
    }

}

// Menu od wybierania operacji w programie

static void commandMode(ArrayList<Integer> array) {

    Scanner scan = new Scanner(System.in);
    String op = " ";
    
    while (!op.equals("q")) {
        System.out.println(ConsoleColors.RESET + "Enter by pokazać dostępne polecenia");
        op = scan.nextLine();

        switch (op) {
        case "r":
            calculatePossibleCars(array);
            System.out.println("");
            createGraph(array);    
            break;

        case "s":
            settingsMenu();
            break;

        case "q":
            System.out.println("Zamykanie programu...");
            System.out.println(ConsoleColors.RESET);
            break;

        default:
            System.out.println("Możliwe operacje:");
            System.out.println(ConsoleColors.RED + "r" + ConsoleColors.RESET + " - Uruchom program");
            System.out.println(ConsoleColors.RED + "s" + ConsoleColors.RESET + " - Ustawienia programu");
            System.out.println(ConsoleColors.RED + "q" + ConsoleColors.RESET + " - Zamykanie programu");
            break;

        }
    }
    scan.close();

}

//dane to samochody osobowe w styczniu bez dostawczych do 3,5 t

public static void main(String[] args) {

    ArrayList<Integer> registeredCars = new ArrayList<Integer>();

    if (args.length > 0) {
        File data = new File(args[0]);

        try (Scanner reader = new Scanner(data)) {
            if (reader.hasNextLine()) {
                reader.nextLine();
            }
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] columns = line.split(",");
                registeredCars.add(Integer.parseInt(columns[1]));
            }
            commandMode(registeredCars);
        } catch (FileNotFoundException e) {
            System.out.println("Nie znaleziono pliku");
        }
        
    } else {
        System.out.println("Nie podano pliku");
    }  

} 
