import java.io.*;
import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - String Processing]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi chuỗi chào hỏi theo định dạng: "MãSV;MãCâuHỏi".
 * 3. Server trả về một chuỗi ngẫu nhiên (bao gồm chữ cái, số và ký tự đặc biệt).
 * 4. Client thực hiện xử lý:
 * - Chỉ giữ lại các ký tự là chữ cái (Letter).
 * - Loại bỏ các ký tự trùng lặp (chỉ giữ lại ký tự xuất hiện đầu tiên).
 * - Giữ nguyên thứ tự xuất hiện của chúng trong chuỗi gốc.
 * 5. Gửi chuỗi kết quả về Server và đóng kết nối.
 * =========================================================================================
 */

public class CYWUO1N5 {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới Server
        Socket s = new Socket("203.162.10.109", 2208);
        
        // Tạo luồng đọc/ghi dữ liệu
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        
        // 2. Gửi mã sinh viên và mã câu hỏi
        bw.write("B22DCDT148;CYWUO1N5");
        bw.newLine(); // Quan trọng: Phải xuống dòng để kết thúc lệnh gửi
        bw.flush();   // Quan trọng: Đẩy dữ liệu đi ngay lập tức
        
        // 3. Nhận chuỗi từ Server
        String in = br.readLine();
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        StringBuilder sb = new StringBuilder();
        
        // Dùng HashSet để kiểm tra trùng lặp cực nhanh (O(1))
        Set<Character> set = new HashSet<>();
        
        // Duyệt qua từng ký tự của chuỗi đầu vào
        for (char c : in.toCharArray()) {
            
            // Logic quan trọng:
            // 1. Character.isLetter(c): Kiểm tra có phải là chữ cái không (bỏ số, bỏ dấu đặc biệt).
            // 2. set.add(c): Thêm vào Set. Hàm này trả về TRUE nếu thêm thành công (chưa có),
            //                trả về FALSE nếu đã tồn tại.
            if (Character.isLetter(c) && set.add(c)) {
                sb.append(c); // Nếu thỏa mãn cả 2 thì thêm vào kết quả
            }
        }
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server
        bw.write(sb.toString());
        bw.newLine();
        bw.flush();
        
        // Đóng kết nối
        s.close();
    }
}