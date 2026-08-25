import java.util.Scanner;

public class KiemTraTamGiac {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== KIỂM TRA 3 CẠNH TAM GIÁC ===");
        
        // Nhập 3 số nguyên
        System.out.print("Nhập cạnh a: ");
        int a = scanner.nextInt();
        
        System.out.print("Nhập cạnh b: ");
        int b = scanner.nextInt();
        
        System.out.print("Nhập cạnh c: ");
        int c = scanner.nextInt();
        
        // Kiểm tra điều kiện tam giác
        if (a > 0 && b > 0 && c > 0) {
            if (a + b > c && a + c > b && b + c > a) {
                System.out.println("Ba số " + a + ", " + b + ", " + c + " là độ dài 3 cạnh của một tam giác!");
                
                // Phân loại tam giác (nâng cao)
                if (a == b && b == c) {
                    System.out.println("Đây là tam giác đều!");
                } else if (a == b || a == c || b == c) {
                    System.out.println("Đây là tam giác cân!");
                } else if (a*a + b*b == c*c || a*a + c*c == b*b || b*b + c*c == a*a) {
                    System.out.println("Đây là tam giác vuông!");
                } else {
                    System.out.println("Đây là tam giác thường!");
                }
            } else {
                System.out.println("Ba số " + a + ", " + b + ", " + c + " KHÔNG phải là độ dài 3 cạnh của một tam giác!");
                System.out.println("Lý do: Tổng 2 cạnh phải lớn hơn cạnh còn lại!");
            }
        } else {
            System.out.println("Độ dài các cạnh phải là số dương!");
        }
        
        scanner.close();
    }
}