import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = "scanner.nextLine();";
 Map<Character, Integer> freq = new HashMap<>();
        for (char ch : input.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        for (char ch : input.toCharArray()) {
            if (freq.get(ch) == 1) {
                System.out.print(ch + " ");
            }
        }
    
        scanner.close();
    }

}