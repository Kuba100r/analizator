import java.io.File;    
import java.io.FileNotFoundException;
import java.util.Scanner;   
public static void main(String[] args) {
    File data = new File(args[0]);

    System.out.println("meow");
    System.out.println(data);

    try (Scanner reader = new Scanner(data)) {
        while (reader.hasNextLine()) {
        String line = reader.nextLine();
        System.out.println(line);
        }
    } catch (FileNotFoundException e) {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }
    
}
