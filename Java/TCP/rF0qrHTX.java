import java.io.*;
import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - Data Stream - Caesar Cipher]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Sử dụng DataInputStream/DataOutputStream.
 * 3. Gửi chuỗi chào hỏi "MãSV;MãCâuHỏi" bằng hàm writeUTF().
 * 4. Server sẽ gửi về:
 * - Một chuỗi văn bản (String str) -> Dùng readUTF().
 * - Một số nguyên (int s) biểu thị độ dịch chuyển -> Dùng readInt().
 * 5. Thực hiện mã hóa Caesar cho chuỗi str với độ dịch s:
 * - Chỉ dịch chuyển các ký tự chữ cái (a-z, A-Z).
 * - Nếu dịch quá 'z' hoặc 'Z' thì quay vòng lại (ví dụ: 'z' dịch 1 thành 'a').
 * - Giữ nguyên các ký tự đặc biệt hoặc số.
 * 6. Gửi chuỗi kết quả đã mã hóa về Server bằng writeUTF().
 * =========================================================================================
 */

public class rF0qrHTX {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối Server
        Socket socket = new Socket("203.162.10.109", 2207);
        
        // 2. Tạo luồng Data Stream
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        DataInputStream dis = new DataInputStream(socket.getInputStream());
        
        // 3. Gửi thông tin sinh viên
        dos.writeUTF("B22DCDT148;rF0qrHTX");
        dos.flush();
        
        // 4. Nhận dữ liệu đầu vào
        // Lưu ý thứ tự: Server gửi String trước, Int sau
        String str = dis.readUTF(); // Chuỗi cần mã hóa
        int s = dis.readInt();      // Số bước dịch chuyển (Shift key)
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC (CAESAR CIPHER) ---
        
        String result = "";
        
        // Duyệt qua từng ký tự của chuỗi
        for (char c : str.toCharArray()) {
            
            // Xử lý chữ in hoa (Upper Case)
            if (Character.isUpperCase(c)) {
                // Công thức Caesar:
                // 1. (c - 'A'): Chuyển ký tự về dạng số từ 0-25 (A=0, B=1,...)
                // 2. + s: Cộng thêm độ dịch
                // 3. % 26: Chia lấy dư cho 26 để xử lý quay vòng (nếu vượt quá Z thì quay về A)
                // 4. + 'A': Chuyển ngược từ số về lại ký tự ASCII
                char encrypted = (char) ('A' + (c - 'A' + s) % 26);
                result += encrypted;
            } 
            // Xử lý chữ thường (Lower Case)
            else if (Character.isLowerCase(c)) {
                // Tương tự in hoa nhưng mốc là 'a'
                char encrypted = (char) ('a' + (c - 'a' + s) % 26);
                result += encrypted;
            } 
            // Các ký tự khác (số, dấu cách...) giữ nguyên
            else {
                result += c; 
            }
        }
        
        // --- KẾT THÚC XỬ LÝ ---

        // 6. Gửi kết quả về Server
        dos.writeUTF(result);
        
        // Đóng kết nối
        socket.close();
    }
}