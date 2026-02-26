import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Bai5 {

    static List<Patient> patientList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    dischargePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 5);
    }

    // 1. Thêm bệnh nhân
    public static void addPatient() {

        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        if (findPatientById(id) != null) {
            System.out.println("ID đã tồn tại!");
            return;
        }

        System.out.print("Nhập họ tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        patientList.add(new Patient(id, name, age, diagnosis));
        System.out.println("Tiếp nhận thành công.");
    }

    // 2. Cập nhật chẩn đoán
    public static void updateDiagnosis() {

        System.out.print("Nhập ID cần cập nhật: ");
        String id = sc.nextLine();

        Patient p = findPatientById(id);

        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân.");
            return;
        }

        System.out.print("Nhập chẩn đoán mới: ");
        String newDiagnosis = sc.nextLine();
        p.setDiagnosis(newDiagnosis);

        System.out.println("Cập nhật thành công.");
    }

    // 3. Xuất viện
    public static void dischargePatient() {

        System.out.print("Nhập ID cần xuất viện: ");
        String id = sc.nextLine();

        Patient p = findPatientById(id);

        if (p == null) {
            System.out.println("Không tìm thấy bệnh nhân.");
            return;
        }

        patientList.remove(p);
        System.out.println("Đã xuất viện.");
    }

    // 4. Sắp xếp
    public static void sortPatients() {

        Collections.sort(patientList, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {

                // Tuổi giảm dần
                if (p2.getAge() != p1.getAge()) {
                    return p2.getAge() - p1.getAge();
                }

                // Nếu bằng tuổi → tên A-Z
                return p1.getFullName().compareTo(p2.getFullName());
            }
        });

        System.out.println("Danh sách sau khi sắp xếp:");
        for (Patient p : patientList) {
            System.out.println(p);
        }
    }

    // Tìm bệnh nhân theo ID
    public static Patient findPatientById(String id) {
        for (Patient p : patientList) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
}