import java.util.Scanner;

// 1. Model đại diện cho Sinh viên
class Student {
    private static int idCounter = 1; // Biến dùng chung để đếm số thứ tự sinh viên
    String id;
    String name;
    double marks;
    String rank;

    public Student(String name, double marks) {
        this.id = "S" + (idCounter++); // Tự động gán ID (ví dụ: S1) rồi tăng biến đếm lên
        this.name = name;
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    // Logic xếp loại theo bảng yêu cầu trong đề bài
    private String calculateRank(double marks) {
        if (marks < 5.0) return "Fail";
        if (marks < 6.5) return "Medium";
        if (marks < 7.5) return "Good";
        if (marks < 9.0) return "Very Good";
        return "Excellent";
    }
    // Hàm cập nhật thông tin khi Edit
    public void updateInfo(String newName, double newMarks) {
        this.name = newName;
        this.marks = newMarks;
        this.rank = calculateRank(newMarks);
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-20s | Marks: %-5.1f | Rank: %-10s", id, name, marks, rank);
    }
}

// 2. Node cho Linked List
class Node {
    Student data;
    Node next;

    public Node(Student data) {
        this.data = data;
        this.next = null;
    }
}

// 3. Lớp quản lý chính (ADT & Algorithms)
class StudentManagement {
    private Node head;

    // P4: Chức năng Thêm sinh viên (Add)
    public void addStudent(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Added successfully.");
    }
    // Hàm bổ trợ: Tìm và trả về đối tượng Student nếu có, nếu không trả về null
    public Student getStudentById(String id) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.id.equals(id)) {
                return temp.data; // Trả về đối tượng tìm thấy
            }
            temp = temp.next;
        }
        return null; // Không tìm thấy
    }

    // P4: Chức năng Sửa sinh viên (Edit)
    public void editStudent(String id, String newName, double newMarks) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.id.equals(id)) {
                // SỬA TẠI ĐÂY: Gọi hàm updateInfo thay vì tạo "new Student"
                temp.data.updateInfo(newName, newMarks);
                System.out.println("Updated successfully.");
                return;
            }
            temp = temp.next;
        }
        System.err.println("Student not found!");
    }

    // P4: Chức năng Xóa sinh viên (Delete)
    public void deleteStudent(String id) {
        if (head == null) return;
        if (head.data.id.equals(id)) {
            head = head.next;
            System.out.println("Deleted successfully.");
            return;
        }
        Node temp = head;
        while (temp.next != null && !temp.next.data.id.equals(id)) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Deleted successfully.");
        } else {
            System.err.println("Student not found!");
        }
    }

    // P4: Chức năng Tìm kiếm (Search)
    public void searchById(String id) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.id.equals(id)) {
                System.out.println("Found: " + temp.data);
                return;
            }
            temp = temp.next;
        }
        System.out.println("No student found with ID: " + id);
    }

    // P4/M2: Thuật toán Sắp xếp (Bubble Sort - cơ bản)
    public void bubbleSort() {
        if (head == null || head.next == null) return;
        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                if (current.data.marks < current.next.data.marks) { // Sắp xếp giảm dần theo điểm
                    Student temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
        System.out.println("Sorted using Bubble Sort.");
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
// 4. Interface điều khiển (Main)
public class Main {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student by ID");
            System.out.println("5. Sort Students by Marks");
            System.out.println("6. Display All Students");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            // P5: Error Handling cơ bản cho menu
            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("--- Adding New Student ---");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    double marks = -1;
                    while (marks < 0 || marks > 10) {
                        try {
                            System.out.print("Enter Marks (0-10): ");
                            marks = Double.parseDouble(sc.nextLine());
                            if (marks < 0 || marks > 10) System.err.println("Marks must be between 0 and 10.");
                        } catch (Exception e) {
                            System.err.println("Invalid marks! Please enter a number.");
                        }
                    }

                    // Tạo sinh viên mới (ID sẽ tự nhảy)
                    Student newStu = new Student(name, marks);
                    sm.addStudent(newStu);
                    System.out.println("System assigned ID: " + newStu.id);
                    break;
                case 2:
                    System.out.println("--- Editing Student ---");
                    System.out.print("Enter ID to edit: ");
                    String eid = sc.nextLine();

                    // KIỂM TRA TỒN TẠI TRƯỚC
                    Student foundStudent = sm.getStudentById(eid);

                    if (foundStudent == null) {
                        System.err.println("Error: Student with ID " + eid + " not found!");
                        // Không làm gì thêm, quay lại menu chính
                    } else {
                        // Nếu tìm thấy, hiển thị thông tin cũ để người dùng biết mình đang sửa ai
                        System.out.println("Student found: " + foundStudent.name + " (Current Marks: " + foundStudent.marks + ")");

                        System.out.print("Enter New Name: ");
                        String ename = sc.nextLine();

                        // Error Handling cho điểm mới
                        double emarks = -1;
                        while (emarks < 0 || emarks > 10) {
                            try {
                                System.out.print("Enter New Marks (0-10): ");
                                emarks = Double.parseDouble(sc.nextLine());
                                if (emarks < 0 || emarks > 10) {
                                    System.err.println("Marks must be 0-10.");
                                }
                            } catch (NumberFormatException e) {
                                System.err.println("Invalid input! Please enter a number.");
                            }
                        }

                        // Thực hiện cập nhật
                        sm.editStudent(eid, ename, emarks);
                    }
                    break;
                case 3:
                    System.out.print("Enter ID to delete: ");
                    String did = sc.nextLine();

                    // Kiểm tra trước khi xóa
                    Student delStudent = sm.getStudentById(did);
                    if (delStudent == null) {
                        System.err.println("Error: Student with ID " + did + " not found!");
                    } else {
                        System.out.print("Are you sure you want to delete student: " + delStudent.name + "? (y/n): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            sm.deleteStudent(did);
                        } else {
                            System.out.println("Delete cancelled.");
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter ID to search: "); String sid = sc.nextLine();
                    sm.searchById(sid);
                    break;
                case 5:
                    sm.bubbleSort();
                    sm.displayAll();
                    break;
                case 6:
                    sm.displayAll();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}