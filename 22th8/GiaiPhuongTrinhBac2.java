import java.util.Scanner;

public class GiaiPhuongTrinhBac2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== GIẢI PHƯƠNG TRÌNH BẬC 2 ===");
        System.out.println("Phương trình có dạng: ax² + bx + c = 0");
        
        // Nhập hệ số
        System.out.print("Nhập hệ số a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Nhập hệ số b: ");
        double b = scanner.nextDouble();
        
        System.out.print("Nhập hệ số c: ");
        double c = scanner.nextDouble();
        
        // Kiểm tra và giải phương trình
        if (a == 0) {
            // Phương trình bậc 1
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Phương trình có vô số nghiệm!");
                } else {
                    System.out.println("Phương trình vô nghiệm!");
                }
            } else {
                double x = -c / b;
                System.out.printf("Phương trình có nghiệm duy nhất: x = %.2f\n", x);
            }
        } else {
            // Tính delta
            double delta = b * b - 4 * a * c;
            
            if (delta < 0) {
                System.out.println("Phương trình vô nghiệm!");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.printf("Phương trình có nghiệm kép: x = %.2f\n", x);
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.printf("Phương trình có 2 nghiệm phân biệt:\n");
                System.out.printf("x1 = %.2f\n", x1);
                System.out.printf("x2 = %.2f\n", x2);
            }
        }
        
        scanner.close();
    }
}