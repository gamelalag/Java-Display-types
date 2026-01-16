import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n---- MENU HIỂN THỊ HÌNH ----");
            System.out.println("1. Print the rectangle");
            System.out.println("2. Print the square triangle (Bottom-left)");
            System.out.println("3. Print the square triangle (Top-left)");
            System.out.println("4. Print isosceles triangle");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1: // Hình chữ nhật
                    System.out.println("1. Print the rectangle:");
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 7; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 2: // Tam giác vuông bottom-left
                    System.out.println("2. Print the square triangle (Bottom-left):");
                    for (int i = 1; i <= 5; i++) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 3: // Tam giác vuông top-left
                    System.out.println("3. Print the square triangle (Top-left):");
                    for (int i = 5; i >= 1; i--) {
                        for (int j = 1; j <= i; j++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    }
                    break;

                case 4: // Tam giác cân
                    System.out.println("4. Print isosceles triangle:");
                    int height = 5;
                    for (int i = 1; i <= height; i++) {
                        // In khoảng trắng
                        for (int j = 1; j <= height - i; j++) {
                            System.out.print(" ");
                        }
                        // In dấu sao (số lượng lẻ: 2*i - 1)
                        for (int k = 1; k <= (2 * i - 1); k++) {
                            System.out.print("*");
                        }
                        System.out.println();
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        input.close();
    }
}