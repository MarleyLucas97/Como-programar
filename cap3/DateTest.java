package cap3;

public class DateTest {
    public static void main(String[] args) {
        
        Date date = new Date(4, 14, 2026);

        System.out.println("Today is:");
        System.out.printf("%s", date.displayDate());
    }
}
