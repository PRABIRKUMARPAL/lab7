import java.util.Scanner;

class NegativeNumberException extends Exception {

    public NegativeNumberException() {
        super();
    }
}

public class Test {

    void ProcessInput(int n) throws NegativeNumberException {

        if (n < 0) {
            throw new NegativeNumberException();
        } else {
            System.out.println("Double value: " + (n * 2));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number  ");
        int n = sc.nextInt();

        Test t = new Test();

        try {
            t.ProcessInput(n);
        } catch (NegativeNumberException e) {
            System.out.println("Caught the exception");
        }

        sc.close();
    }
}
