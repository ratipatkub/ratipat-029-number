import java.util.Scanner;
public class Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;
        int sentinelValue = -1;
        int count = 0;
        boolean isCorrect = false;

        while (!isCorrect) {
            System.out.print("กรุณาป้อนตัวเลข (-1 เพื่อหยุด): ");
            number = scanner.nextInt();

            if (number == -1) break;


            count++;           
        }
        System.out.println("ผลลัพธ์สถิติ");
        System.out.println("จำนวนตัวเลขทั้งหมด : "+count);
    }
}