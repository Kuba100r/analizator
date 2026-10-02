import java.io.File;    
import java.io.FileNotFoundException;
import java.util.Scanner;  
//dane to samochody osobowe w styczniu bez dostawczych do 3,5 t
static void printArray(int[] array) {
    for (int i = 1; i < array.length; i++) {
        System.out.println(array[i]);
    }
}

static void test(int[] array, double precision) {
    int allCars = 0;
    for (int i = 1; i < array.length; i++) {
        allCars =+ array[i];
    }
    int lastRegisteredCars = array[array.length - 1];
    int diff = allCars / (array.length);

    System.out.print(Math.round((-(diff * 0.05) + diff) + lastRegisteredCars));
    System.out.print(" <-> ");
    System.out.print(Math.round(((diff * 0.05) + diff) + lastRegisteredCars));

}

public static void main(String[] args) {

    File data = new File(args[0]);
    // String precision = (args.length > 1) ? args[1] : 0.05;
    
    int lines = 0;
    try (Scanner testReader = new Scanner(data)) {
        while (testReader.hasNextLine()) {
            lines += 1;
            testReader.nextLine();
        }
        testReader.close();

    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
    }
    // tworzenie arraya
    int[] registeredCars = new int[lines + 1];
    registeredCars[0] = 1; //testowa wartosc

    //odczyt danych
    int arrayLine = 0;
    try (Scanner reader = new Scanner(data)) {
        while (reader.hasNextLine()) {
            arrayLine += 1;
            String line = reader.nextLine();
            registeredCars[arrayLine] = Integer.parseInt(line.substring(11, 16));
        }

    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }

    printArray(registeredCars);
    test(registeredCars);
    
} 
