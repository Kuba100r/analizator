import java.io.File;    
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;  

public class ConsoleColors {
    // Reset
    public static final String RESET = "\033[0m";  // Text Reset

    // Regular Colors
    public static final String BLACK = "\033[0;30m";   // BLACK
    public static final String RED = "\033[0;31m";     // RED
    public static final String GREEN = "\033[0;32m";   // GREEN
    public static final String YELLOW = "\033[0;33m";  // YELLOW
    public static final String BLUE = "\033[0;34m";    // BLUE
    public static final String PURPLE = "\033[0;35m";  // PURPLE
    public static final String CYAN = "\033[0;36m";    // CYAN
    public static final String WHITE = "\033[0;37m";   // WHITE
    public static final String ORANGE = "\033[38;5;208m";   // ORANGE

}

//dane to samochody osobowe w styczniu bez dostawczych do 3,5 t
static void printArray(ArrayList<Integer> array) {
    for (int i = 0; i < array.size(); i++) {
        System.out.println(array.get(i));
    }
}

static void newCalc(ArrayList<Integer> array) {
    double alpha = 0.4;
    double possibleRegisteredCars = array.get(0);
    
    for (int i = 1; i < array.size(); i++) {
        possibleRegisteredCars = alpha * array.get(i) + (1 - alpha) * possibleRegisteredCars;
    }

    System.out.println(ConsoleColors.WHITE + "Prognozowana ilość zarejestrowanych samochów ~" + Math.round(possibleRegisteredCars));
}

static String createLine(ArrayList<Integer> array, Integer Value, Integer scale) {
    String line = Value + " ";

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

static void createGraph(ArrayList<Integer> array) {
    int resoultion = 13;
    int scale = 5000;

    for (int i = resoultion; i >= 2; i--) {
        System.out.println(ConsoleColors.CYAN + createLine(array, (i * scale), scale));
    }

    // System.out.println(ConsoleColors.RED + createLine(array, 50000));
    // System.out.println(ConsoleColors.ORANGE + createLine(array, 45000));
    // System.out.println(ConsoleColors.YELLOW + createLine(array, 40000));
    // System.out.println(ConsoleColors.GREEN + createLine(array, 35000));
    // System.out.println(ConsoleColors.BLUE + createLine(array, 30000));
    // System.out.println(ConsoleColors.BLUE + createLine(array, 25000));
    // System.out.println(ConsoleColors.PURPLE + createLine(array, 20000));
    // System.out.println(ConsoleColors.PURPLE + createLine(array, 15000));

}

public static void main(String[] args) {

    File data = new File(args[0]);
    // String precision = (args.length > 1) ? args[1] : 0.05;
    // tworzenie arraya
    ArrayList<Integer> registeredCars = new ArrayList<Integer>();

    //odczyt danych
    try (Scanner reader = new Scanner(data)) {
        while (reader.hasNextLine()) {
            String line = reader.nextLine();
            registeredCars.add(Integer.parseInt(line.substring(11, 16)));// automatyczne dobieranie dlugosci a najlepiej przerobic na csv
        }

    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }

    newCalc(registeredCars);
    System.out.println("");
    createGraph(registeredCars);
    
} 
