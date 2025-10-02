import java.util.Scanner;

public class perulangan {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Input");
        int n = input.nextInt();
        
        System.out.println("(ouput: ) ");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.err.println("*");
            }
        }
    }
}
                
            
            