import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Bạn muốn nhập chuỗi N lần (1) hay chập cho tới khi có dấu hiệu dừng 'Exit' (2)");
        Scanner sc = new Scanner(System.in);
        int n =1;
        int errorCount = 0;
        List<Integer> list = new ArrayList<>();
        Loop:
        while (true) {
            try{
                n = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập op là định sạng số nguyên");

            }
            switch (n){
                case 1:
                    System.out.println("Nhập số lần bạn muốn nhập chuỗi");
                    int times = 0;
                    try{
                        times = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.err.println("Vui lòng nhập số lần là định sạng số nguyên");
                    }

                    for (int i = 0; i < times; i++) {
                        System.out.println("Nhập chuỗi thứ " + (i + 1));
                        try {
                            int num = Integer.parseInt(sc.nextLine());
                            list.add(num);
                        } catch (NumberFormatException e) {
                            errorCount++;
                        }
                    }
                    break Loop;
                case 2:
                    while (true) {
                        System.out.println("Nhập chuỗi (gõ 'Exit' để dừng):");
                        String input = sc.nextLine();
                        if (input.equalsIgnoreCase("Exit")) {
                            break Loop;
                        }
                        try {
                            int num = Integer.parseInt(input);
                            list.add(num);
                        } catch (NumberFormatException e) {
                            errorCount++;
                        }
                    }
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn 1 hoặc 2.");
            }
        }
        System.out.println("Bạn đã nhập " + list.size() + " chuỗi hợp lệ.");
        System.out.println("Bạn đã nhập " + errorCount + " chuỗi không hợp lệ");
        System.out.println("Chuỗi hợp lệ bạn đã nhập: " + list);

    }
}