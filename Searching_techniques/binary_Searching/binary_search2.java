import java.util.Arrays;
import java.util.Scanner;
class binary{
    binary()
    {
        System.out.println("Enter A Array Range:");
        Scanner sc = new Scanner(System.in);
        int Range = sc.nextInt();
        System.out.println("Enter A Numbers:");
        int [] A = new int[Range];
        for(int i = 0; i < Range; i++)
        {
            A[i]=sc.nextInt();
        }
        Arrays.sort(A);
        System.out.println("Enter A Number To A Search:");
        int search = sc.nextInt();
        int l = 0;
        int r = Range - 1;
        boolean found = false;
        while (l <= r) {

            int mid = l + (r - l) / 2;

            if (A[mid] == search) 
            {
                System.out.println("Number founded");
                System.out.println("At position"+(mid-1));
                found = true;
                break;
            } 
            else if (A[mid] < search) 
            {
                l = mid + 1;
            } 
            else
            {
                r = mid - 1;
            }
        }
        if (!found)
        {
            System.out.println("Number not found in the array.");
        } 
        
        sc.close();
    }   

}





public class binary_search2 {
    public static void main(String[] args) {
        new binary();
        
    }
    
}
