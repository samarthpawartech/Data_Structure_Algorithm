import java.util.Scanner;

public class bubble_sort2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A Range :");
        int x = sc.nextInt();
        System.out.println("Enter A Student name :");
        String [] A = new String[x];
        for (int i = 0; i < x; i++) {
            A[i] = sc.next();
        }
    for (int j=0; j<x-1;j++)
        for(int i=0; i < x-1;i++)
        {
            if(A[i].compareTo(A[i+1]) > 0)
            {
                String temp;
                temp = A[i];
                A[i] = A[i+1];
                A[i+1] = temp;
            }
        }
        System.out.println("Sorted Array:");
        for(int i=0;i<x;i++)
        {
            
            System.out.println(A[i]+" ");
        }
        sc.close();
    }

}
