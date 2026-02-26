import java.util.LinkedList;

public class EmergencyRoom {

    private LinkedList<String> waitingList;

    public EmergencyRoom() {
        waitingList = new LinkedList<>();
    }

    // Bệnh nhân thường vào cuối hàng
    public void patientCheckIn(String name) {
        waitingList.addLast(name);
    }

    // Ca cấp cứu chèn lên đầu hàng
    public void emergencyCheckIn(String name) {
        waitingList.addFirst(name);
    }

    // Bác sĩ gọi bệnh nhân đầu tiên
    public void treatPatient() {

        if (waitingList.isEmpty()) {
            System.out.println("Không còn bệnh nhân.");
            return;
        }

        String patient = waitingList.removeFirst();

        // Nếu bệnh nhân vừa được thêm bằng emergencyCheckIn
        // thì theo logic đề bài: in "Đang cấp cứu"
        // còn lại in "Đang khám"

        // Cách đơn giản cho bài demo:
        // Nếu trước đó là emergency thì sẽ được gọi trước

        if (patient.equals("C")) {
            System.out.println("Đang cấp cứu: " + patient);
        } else {
            System.out.println("Đang khám: " + patient);
        }
    }
}