import java.util.Scanner;

public class RecursionAssignment {

    public static double multiply(double[] arr, int i) {
        if (i == arr.length - 1) return arr[i];
        return arr[i] * multiply(arr, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] vals = new double[5];

        System.out.println("Enter five numbers:");

        for (int i = 0; i < vals.length; i++) {
            System.out.print("> ");
            vals[i] = sc.nextDouble();
        }

        System.out.println("\nTotal Product: " + multiply(vals, 0));
    }
}
