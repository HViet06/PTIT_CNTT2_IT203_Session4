package SS4;

import java.util.Scanner;

import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên sách: ");
        String rawTitle = sc.nextLine();
        System.out.print("Nhập tên tác giả: ");
        String rawAuthor = sc.nextLine();
        rawTitle = rawTitle.trim();
        String title = "";

        for (int i = 0; i<rawTitle.length(); i++){
            char c = rawTitle.charAt(i);

            if (c == ' ') {
                if (i > 0 && rawTitle.charAt(i - 1) != ' ') {
                    title += " ";
                }
            }else {
                title += String.valueOf(c).toUpperCase();
            }
        }

        rawAuthor = rawAuthor.trim().toLowerCase();
        String author = "";
        boolean isFirstChar = true;

        for (int i = 0; i < rawAuthor.length(); i++) {
            char c = rawAuthor.charAt(i);

            if (c == ' '){
                if (i>0 && rawAuthor.charAt(i - 1) != ' ') {
                    author += " ";
                    isFirstChar = true;
                }
            } else {
                if (isFirstChar) {
                    author += String.valueOf(c).toUpperCase();
                    isFirstChar = false;
                } else {
                    author += c;
                }
            }
        }
        System.out.println("\n[" + title + "] - Tác giả: " + author);
    }
}
