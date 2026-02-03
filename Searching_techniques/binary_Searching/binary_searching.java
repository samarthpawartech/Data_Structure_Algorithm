import java.util.Arrays;
import java.util.Scanner;

class Binary {
    Binary() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements:");
        int x = sc.nextInt(); 
        int[] A = new int[x];

        System.out.println("Enter the numbers :");
        for (int i = 0; i < x; i++) {
            A[i] = sc.nextInt();
        }

        
        Arrays.sort(A);

        System.out.println("Enter the number to search:");
        int search = sc.nextInt();

        int l = 0;
        int r = x - 1;
        boolean found = false;

        while (l <= r) {
            int m = (l + r) / 2;

            if (A[m] == search) {
                System.out.println("Number is found");
                System.out.println("Position At (1-based index): " + (m + 1));
                found = true;
                break;
            } else if (A[m] < search) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        if (!found) {
            System.out.println("Number not found");
        }

        sc.close();   
    }
}

public class binary_searching{
    public static void main(String[] args) {
        new Binary();
    }
}
