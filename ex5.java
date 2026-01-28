package SS4;

import java.util.regex.*;
import java.util.*;

public class ex5 {
    public static void main(String[] args) {
        String[] logs = {
                "2024-05-20 | User: NguyenVanA | Action: BORROW | BookID: BK12345",
                "2024-05-21 | User: LeThiB | Action: RETURN | BookID: BK12345",
                "2024-05-22 | User: TranC | Action: BORROW | BookID: BK67890",
                "2024-05-23 | User: NguyenVanA | Action: RETURN | BookID: BK67890"
        };
        String pattern = "^(\\d{4}-\\d{2}-\\d{2}) \\| User: (\\w+) \\| Action: (BORROW|RETURN) \\| BookID: (\\w+)$";
        Pattern regex = Pattern.compile(pattern);
        int borrowCount = 0;
        int returnCount = 0;
        for (String log : logs) {
            Matcher matcher = regex.matcher(log);
            if (matcher.matches()) {
                String date = matcher.group(1);
                String user = matcher.group(2);
                String action = matcher.group(3);
                String bookID = matcher.group(4);
                System.out.println("Ngày: " + date);
                System.out.println("Người dùng: " + user);
                System.out.println("Hành động: " + action);
                System.out.println("Mã sách: " + bookID);
                System.out.println("----------------------");

                if (action.equals("BORROW")) borrowCount++;
                else if (action.equals("RETURN")) returnCount++;
            } else {
                System.out.println("Log không đúng định dạng: " + log);
            }
        }

        System.out.println("📊 Thống kê:");
        System.out.println("Số lượt mượn (BORROW): " + borrowCount);
        System.out.println("Số lượt trả (RETURN): " + returnCount);
    }
}