import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static int read() throws FileNotFoundException {
        int money = 0;
        int index = 0;
        DogWalkCompany[] companies = new DogWalkCompany[1000];
        File f = new File("infoFiles/Companies.txt");
        Scanner s = new Scanner(f);

        while (s.hasNextLine()) {
            int[] dogs = new int[24];
            for (int i = 0; i < dogs.length; i++) {
                dogs[i] = s.nextInt();
            }
            companies[index] = new DogWalkCompany(dogs);
            index++;
        }

        DogWalker[] walkers = new DogWalker[(int)Math.pow(10, 4)];

        f = new File("infoFiles/Walkers.txt");
        s = new Scanner(f);
        index = 0;
        while (s.hasNextLine()) {
            int dogs = s.nextInt();
        }
        DogWalkCompany company = companies[s.nextInt()];

        return 0;
    }

}