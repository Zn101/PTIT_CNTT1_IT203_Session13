import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bai6 {

    static List<Medicine> medicineList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MENU KÊ ĐƠN =====");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (< 50000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    removeMedicine();
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicine();
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 6);
    }

    // Tìm thuốc theo ID
    public static Medicine findById(String id) {
        for (Medicine m : medicineList) {
            if (m.getDrugId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // 1. Thêm thuốc
    public static void addMedicine() {

        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Medicine existing = findById(id);

        if (existing != null) {
            System.out.print("Thuốc đã tồn tại. Nhập thêm số lượng: ");
            int addQty = sc.nextInt();
            sc.nextLine();
            existing.setQuantity(existing.getQuantity() + addQty);
            System.out.println("Đã cập nhật số lượng.");
            return;
        }

        System.out.print("Nhập tên thuốc: ");
        String name = sc.nextLine();

        System.out.print("Nhập đơn giá: ");
        double price = sc.nextDouble();

        System.out.print("Nhập số lượng: ");
        int qty = sc.nextInt();
        sc.nextLine();

        medicineList.add(new Medicine(id, name, price, qty));
        System.out.println("Thêm thuốc thành công.");
    }

    // 2. Điều chỉnh số lượng
    public static void updateQuantity() {

        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        Medicine m = findById(id);

        if (m == null) {
            System.out.println("Không tìm thấy thuốc.");
            return;
        }

        System.out.print("Nhập số lượng mới: ");
        int newQty = sc.nextInt();
        sc.nextLine();

        if (newQty == 0) {
            medicineList.remove(m);
            System.out.println("Đã xóa thuốc khỏi đơn.");
        } else {
            m.setQuantity(newQty);
            System.out.println("Cập nhật thành công.");
        }
    }

    // 3. Xóa thuốc
    public static void removeMedicine() {

        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Medicine m = findById(id);

        if (m == null) {
            System.out.println("Không tìm thấy thuốc.");
            return;
        }

        medicineList.remove(m);
        System.out.println("Đã xóa thuốc.");
    }

    // 4. In hóa đơn
    public static void printInvoice() {

        if (medicineList.isEmpty()) {
            System.out.println("Đơn thuốc trống.");
            return;
        }

        double total = 0;

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.println("ID | Tên | Đơn giá | SL | Thành tiền");

        for (Medicine m : medicineList) {
            System.out.println(m);
            total += m.getTotalPrice();
        }

        System.out.println("TỔNG TIỀN: " + total + " VNĐ");

        // Xóa danh sách sau khi in
        medicineList.clear();
        System.out.println("Đã hoàn tất đơn. Danh sách đã được làm mới.");
    }

    // 5. Tìm thuốc giá rẻ
    public static void findCheapMedicine() {

        boolean found = false;

        for (Medicine m : medicineList) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có thuốc giá rẻ.");
        }
    }
}