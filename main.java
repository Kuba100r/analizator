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
}

//dane to samochody osobowe w styczniu bez dostawczych do 3,5 t
static void printArray(ArrayList<Integer> array) {
    for (int i = 0; i < array.size(); i++) {
        System.out.println(array.get(i));
    }
}

static void test(ArrayList<Integer> array) {
    int allCars = 0;
    for (int i = 0; i < array.size(); i++) {
        allCars =+ array.get(i);
    }
    int lastRegisteredCars = array.get(array.size() - 1);
    int diff = allCars / (array.size());

    System.out.print(Math.round((-(diff * 0.05) + diff) + lastRegisteredCars));
    System.out.print(" <-> ");
    System.out.print(Math.round(((diff * 0.05) + diff) + lastRegisteredCars));

}

static void createGraph(ArrayList<Integer> array) {
    String line5 = "45k ";
    String line4 = "40k ";
    String line3 = "35k ";
    String line2 = "30k ";
    String line1 = "25k ";
    //for loop w for loopie zamist 5 for loopow :skull:
    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= 45000) {
            line5 += "█";
        }
        else {
            line5 += " ";
        }
    }
    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= 40000) {
            line4 += "█";
        }
        else {
            line4 += " ";
        }
    }
    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= 35000) {
            line3 += "█";
        }
        else {
            line3 += " ";
        }
    }
    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= 30000) {
            line2 += "█";
        }
        else {
            line2 += " ";
        }
    }
    for (int i = 0; i < array.size(); i++) {
        if (array.get(i) >= 25000) {
            line1 += "█";
        }
        else {
            line1 += " ";
        }
    }
    
    System.out.println(ConsoleColors.RED + line5);
    System.out.println(ConsoleColors.YELLOW + line4);
    System.out.println(ConsoleColors.GREEN + line3);
    System.out.println(ConsoleColors.BLUE + line2);
    System.out.println(ConsoleColors.PURPLE + line1);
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

    // printArray(registeredCars);
    test(registeredCars);
    System.out.println("");
    createGraph(registeredCars);
    // System.out.println(ConsoleColors.RED + "█████");
    // System.out.println(ConsoleColors.RESET + "█████");
    // System.out.println("▒▒▒▒▒");
    
} 
