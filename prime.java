import java.util.Scanner;

class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int num = sc.nextInt();
        int check = 0;

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                check = 1;
            }
        }
        if (check == 0) {
            System.out.println("It is a prime number");
        } else {
            System.out.println("It is not a prime number");

        }
    }
}