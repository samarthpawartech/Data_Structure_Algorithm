import java.util.Scanner;

 class Linear_Searching2 {
    public static void main(String[] args) {
        System.out.println("Enter a range:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); 

        String[] A = new String[n];
        System.out.println("Enter names of students:");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextLine();
        }

        System.out.println("Enter a name to search for:");
        String x = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (x.equals(A[i])) {  
                System.out.println("Entered student found.");
                System.out.println("Found at position: " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Entered student not found.");
        }

        sc.close();
    }
}

