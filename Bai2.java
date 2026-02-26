import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Bai2 {
    public static List<String> removeDuplicateAndSort(List<String> input) {
        List<String> result = new ArrayList<>();
        for (String medicine : input) {
            if (!result.contains(medicine)) {
                result.add(medicine);
            }
        }
        Collections.sort(result);
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng thuốc: ");
        int n = sc.nextInt();
        sc.nextLine();
        List<String> medicines = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên thuốc thứ " + (i + 1) + ": ");
            String name = sc.nextLine();
            medicines.add(name);
        }
        System.out.println("Danh sách ban đầu: " + medicines);
        List<String> result = removeDuplicateAndSort(medicines);
        System.out.println("Danh sách sau khi xử lý: " + result);
        sc.close();
    }
}
