package SS4;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ex3 {
    public static void main(String[] args) {
        String[] transactions = {"BK001-20/01", "BK005-21/01", "BK099-22/01"};
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String today = LocalDate.now().format(formatter);
        long startSB = System.currentTimeMillis();
        StringBuilder reportSB = new StringBuilder();
        reportSB.append("Ngày tạo: ").append(today).append("\n");
        for (String t : transactions) {
            reportSB.append("Giao dịch: ").append(t).append("\n");
        }
        long endSB = System.currentTimeMillis();
        long startStr = System.currentTimeMillis();
        long endStr = System.currentTimeMillis();
        System.out.println(reportSB.toString());
        System.out.println("Số thời gian thực thi đối với StringBuilder: " + (endSB - startSB));
        System.out.println("Số thời gian thực thi đối với String: " + (endStr - startStr));
    }
}