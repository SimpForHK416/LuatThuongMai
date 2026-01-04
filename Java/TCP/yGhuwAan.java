package TCP;

import java.io.*;
import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - Object Stream]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2209.
 * 2. Sử dụng ObjectInputStream và ObjectOutputStream để trao đổi đối tượng.
 * 3. Gửi chuỗi chào hỏi "MãSV;MãCâuHỏi" lên Server.
 * 4. Server gửi về một đối tượng 'Laptop' (gồm thuộc tính: id, code, name, quantity).
 * 5. Thực hiện xử lý dữ liệu trên đối tượng Laptop này:
 * a. Xử lý tên (name): Hoán đổi từ đầu tiên và từ cuối cùng trong tên.
 * Ví dụ: "Dell Inspiron 15" -> "15 Inspiron Dell"
 * b. Xử lý số lượng (quantity): Đảo ngược thứ tự các chữ số của số lượng.
 * Ví dụ: 123 -> 321
 * 6. Gửi đối tượng Laptop đã chỉnh sửa trở lại Server.
 * =========================================================================================
 */

public class yGhuwAan {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới Server
        Socket s = new Socket("203.162.10.109", 2209);
        
        // 2. Tạo luồng Object Stream
        // Lưu ý: Luôn tạo ObjectOutputStream TRƯỚC ObjectInputStream để tránh bị treo (Deadlock) header
        ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
        
        // 3. Gửi thông tin sinh viên
        oos.writeObject("B22DCDT148;yGhuwAan");
        oos.flush();
        
        // 4. Nhận đối tượng Laptop từ Server
        // Cần ép kiểu (Laptop) vì readObject() trả về Object chung chung
        Laptop laptop = (Laptop) ois.readObject();
        System.out.println("Received: " + laptop);
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        // A. Xử lý Tên: Hoán đổi từ đầu và cuối
        // Cắt chuỗi tên thành mảng các từ dựa vào khoảng trắng (\\s+)
        String[] words = laptop.getName().trim().split("\\s+");
        
        // Chỉ xử lý nếu tên có từ 2 từ trở lên
        if (words.length > 1) {
            String temp = words[0]; // Lưu từ đầu
            words[0] = words[words.length - 1]; // Gán từ cuối vào đầu
            words[words.length - 1] = temp;     // Gán từ đầu (đã lưu) vào cuối
            
            // Nối lại thành chuỗi và cập nhật vào object
            laptop.setName(String.join(" ", words));
        }

        // B. Xử lý Số lượng: Đảo ngược số
        // Bước 1: Chuyển số int thành String
        String qtyStr = String.valueOf(laptop.getQuantity());
        
        // Bước 2: Dùng StringBuilder để đảo ngược chuỗi (reverse)
        // Bước 3: Chuyển lại thành int (Integer.parseInt)
        int reversedQty = Integer.parseInt(new StringBuilder(qtyStr).reverse().toString());
        
        // Cập nhật lại vào object
        laptop.setQuantity(reversedQty);

        // --- KẾT THÚC XỬ LÝ ---

        System.out.println("Sending: " + laptop);
        
        // 6. Gửi đối tượng đã sửa về Server
        oos.writeObject(laptop);
        oos.flush();
        
        // Đóng kết nối
        s.close();
    }
}