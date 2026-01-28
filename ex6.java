package SS4;

import java.util.*;
import java.util.regex.*;

public class ex6 {
    public static void main(String[] args) {
        String review = "Cuốn sách này rất tệ, nội dung thật là ngu ngốc và không đáng đọc. Tôi thấy nó quá dở và vô nghĩa! Nội dung lan man, không có chiều sâu, gây khó chịu cho người đọc.";
        List<String> blacklist = Arrays.asList("tệ", "ngu ngốc", "dở", "vô nghĩa", "lan man", "khó chịu");
        for (String badWord : blacklist) {
            String regex = "(?i)\\b" + Pattern.quote(badWord) + "\\b"; //không phân biệt hoa thường
            review = review.replaceAll(regex, "*".repeat(badWord.length()));
        }
        if (review.length() > 200) {
            int cutIndex = 200;
            while (cutIndex < review.length() && review.charAt(cutIndex) != ' ') {
                cutIndex++;
            }
            review = new StringBuilder(review.substring(0, cutIndex)).append("...").toString();
        }
        System.out.println("Review sau khi xử lý:");
        System.out.println(review);
    }
}