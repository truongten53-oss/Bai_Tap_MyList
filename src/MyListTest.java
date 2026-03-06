public class MyListTest {
    public static void main(String[] args) {
        // 1. Khởi tạo danh sách kiểu String
        MyList<String> list = new MyList<>(5); // Khởi tạo với capacity = 5

        System.out.println("--- Bắt đầu Test MyList ---");

        // 2. Test thêm phần tử vào các vị trí
        // Vì trong code của bạn chưa có hàm add(E e) thêm vào cuối,
        // ta sẽ dùng add(index, element) để xây dựng danh sách.
        list.add(0, "Java");    // Index 0
        list.add(1, "Python");  // Index 1
        list.add(2, "C++");     // Index 2

        System.out.println("Size sau khi thêm 3 phần tử: " + list.size()); // Mong đợi: 3

        // 3. Test chèn vào giữa
        list.add(1, "JavaScript"); // Chèn vào index 1, Python và C++ sẽ bị đẩy lùi sau

        // 4. Test phương thức get()
        System.out.println("Phần tử tại index 1: " + list.get(1)); // Mong đợi: JavaScript
        System.out.println("Phần tử tại index 2: " + list.get(2)); // Mong đợi: Python

        // 5. Test phương thức remove()
        String removed = list.remove(0); // Xóa "Java"
        System.out.println("Đã xóa: " + removed);
        System.out.println("Size hiện tại: " + list.size()); // Mong đợi: 3

        // 6. Test in toàn bộ danh sách còn lại
        System.out.print("Danh sách hiện tại: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // 7. Test clear()
        list.clear();
        System.out.println("Size sau khi clear: " + list.size()); // Mong đợi: 0
    }
}