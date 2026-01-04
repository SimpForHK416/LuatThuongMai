import java.io.*;
import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - Data Stream]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Sử dụng luồng DataInputStream và DataOutputStream để xử lý dữ liệu.
 * 3. Gửi chuỗi chào hỏi "MãSV;MãCâuHỏi" lên Server bằng hàm writeUTF().
 * 4. Server sẽ gửi về 2 số nguyên (int a, int b). Client dùng readInt() để nhận.
 * 5. Thực hiện tính toán:
 * - Tính tổng: sum = a + b
 * - Tính tích: product = a * b
 * 6. Gửi kết quả về Server theo thứ tự:
 * - Gửi tổng trước.
 * - Gửi tích sau.
 * =========================================================================================
 */

public class java2XnwW79n {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới Server
        Socket s = new Socket("203.162.10.109", 2207);
        
        // Tạo luồng Data Stream (Quan trọng: Bài này KHÔNG dùng BufferedReader/Writer)
        DataOutputStream os = new DataOutputStream(s.getOutputStream());
        DataInputStream is = new DataInputStream(s.getInputStream());
        
        // 2. Gửi mã sinh viên và mã câu hỏi
        // writeUTF: Gửi chuỗi kèm theo độ dài của chuỗi (định dạng đặc biệt của Java)
        os.writeUTF("B22DCDT148;2XnwW79n");
        os.flush(); // Đẩy dữ liệu đi ngay
        
        // 3. Nhận 2 số nguyên từ Server
        // readInt(): Đọc 4 bytes tiếp theo và chuyển thành số int
        int a = is.readInt();
        int b = is.readInt();
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        // Tính tổng và tích
        int sum = a + b;
        int product = a * b;
        
        // --- KẾT THÚC XỬ LÝ ---

        // 4. Gửi kết quả về Server
        // Lưu ý: Đề bài yêu cầu gửi Tổng trước, Tích sau (hoặc ngược lại tùy đề, phải đọc kỹ)
        // Ở đây code đang gửi: Tổng -> Tích
        os.writeInt(sum);
        os.writeInt(product);
        
        // Đóng kết nối
        s.close();
    }
}