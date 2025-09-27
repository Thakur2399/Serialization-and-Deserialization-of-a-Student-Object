import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers separated by spaces:");
        String inputLine = sc.nextLine();

        String[] inputs = inputLine.split(" ");

        for (String str : inputs) {
            int value = Integer.parseInt(str);
            numbers.add(value);  
        }

        int sum = 0;
        for (Integer num : numbers) {
            sum += num; 
        }

        System.out.println("The sum of the entered integers is: " + sum);

        sc.close();
    }
}