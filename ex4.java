package SS4;

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập mã thẻ thư viện: ");
        String cardID = scanner.nextLine().trim();

        if (!cardID.matches("^[A-Z]{2}\\d{9}$")) {
            System.out.println("Mã thẻ không đúng định dạng tổng thể!");
            if (!cardID.matches("^[A-Z]{2}.*")) {
                System.out.println("Thiếu tiền tố 2 chữ cái viết hoa (VD: TV)");
            }
            if (!cardID.matches("^[A-Z]{2}\\d{4}.*")) {
                System.out.println("Năm không hợp lệ (phải là 4 chữ số sau tiền tố)");
            } else {
                String yearStr = cardID.substring(2, 6);
                try {
                    int year = Integer.parseInt(yearStr);
                    if (year < 2000 || year > 2026) {
                        System.out.println("Năm không hợp lệ (phải từ 2000 đến 2026)");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Năm không hợp lệ (không phải số)");
                }
            }
            if (cardID.length() != 11) {
                System.out.println("Độ dài mã thẻ phải đúng 11 ký tự");
            }
        } else {
            System.out.println("Mã thẻ hợp lệ!");
        }
    }
}