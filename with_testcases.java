import java.util.*;

public class with_testcases {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of test cases:");
        int t = sc.nextInt();

        while(t-- > 0) {
            System.out.println("Enter number:");
            int n = sc.nextInt();
            int temp = n;
            int rev = 0;

            while(n != 0) {
                int dig = n % 10;
                rev = rev * 10 + dig;
                n = n / 10;
            }

            if(rev == temp) {
                System.out.println("Number is palindrome");
            } else {
                System.out.println("Number is not palindrome");
            }
        }

        sc.close();
    }
}