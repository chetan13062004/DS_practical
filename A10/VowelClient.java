import java.rmi.*;
import java.util.Scanner;

public class VowelClient {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            VowelIntf obj = (VowelIntf) Naming.lookup("rmi://localhost/vowelservice");

            System.out.print("Enter a word: ");
            String word = sc.nextLine();

            int result = obj.countVowels(word);

            System.out.println("Number of vowels = " + result);

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}