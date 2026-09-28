import java.util.Scanner;   
public static void main(String[] args) {
    File data = new File(args[0]);

    int[] registeredCars = new int[50];
    registeredCars[0] = 1; //testowa wartosc, ^^^ dodac nad tym by dlugosc arraya byla iloscia lini w danych 

    try (Scanner reader = new Scanner(data)) {
        while (reader.hasNextLine()) {

            String line = reader.nextLine();
            int x = Integer.parseInt(line.substring(11, 16));
            registeredCars[registeredCars.length - 1] = x;
            System.out.println(x);
            System.out.println(registeredCars.length - 1);
            
        }

        System.out.println(registeredCars[49]);

    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }
    
} 
