import java.util.Scanner;

public class Loopnum {
    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        int max = 0;
        int min = 0;
        int even = 0;
        int odd = 0;

        IO.println("Import Number");
        int n = SC.nextInt();

        do {
            IO.println("Import Number");
            int m = SC.nextInt();

        } while (n == -1){
            IO.println(" ไม่มีข้อมูลตัวเลข ");
        }
    }// The `while (n == -1);` statement creates an infinite loop that will continue
}
// if () {
// IO.println(" ไม่มีข้อมูลตัวเลข ");
// }else if()