import java.io.*;
import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - String Processing]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi chuỗi chào hỏi: "MãSV;MãCâuHỏi".
 * 3. Server trả về một chuỗi ngẫu nhiên (chứa cả số, ký tự đặc biệt, chữ cái lặp lại).
 * 4. Client thực hiện xử lý chuỗi:
 * - Chỉ giữ lại các ký tự là chữ cái (Letter).
 * - Loại bỏ các ký tự trùng nhau (chỉ giữ lại lần xuất hiện đầu tiên).
 * - Quan trọng: Giữ nguyên thứ tự xuất hiện của các ký tự.
 * 5. Gửi chuỗi kết quả về Server.
 * =========================================================================================
 */

public class w4kHj6S6b {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới Server
        Socket s = new Socket("203.162.10.109", 2208);
        
        // Thiết lập thời gian chờ (Timeout) là 5 giây
        // (Phòng trường hợp mạng lag hoặc Server không phản hồi thì tự ngắt, tránh treo bài thi)
        s.setSoTimeout(5000); 

        // Tạo luồng đọc/ghi dữ liệu (Dạng Text)
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));

        // 2. Gửi thông tin sinh viên
        bw.write("B22DCDT148;4kHj6S6b");
        bw.newLine(); // Xuống dòng (Kết thúc lệnh gửi)
        bw.flush();   // Đẩy dữ liệu đi
        
        // 3. Nhận chuỗi từ Server
        String str = br.readLine();

        // --- BẮT ĐẦU XỬ LÝ LOGIC ---

        // Sử dụng LinkedHashSet:
        // - Set: Đảm bảo không có phần tử trùng lặp.
        // - Linked: Đảm bảo giữ nguyên thứ tự chèn vào (Insertion Order).
        // (Dù logic bên dưới append trực tiếp vào StringBuilder, nhưng dùng LinkedHashSet là thói quen tốt cho bài này)
        Set<Character> set = new LinkedHashSet<>();
        StringBuilder sb = new StringBuilder();

        // Duyệt từng ký tự trong chuỗi nhận được
        for (char c : str.toCharArray()) {
            
            // Điều kiện lọc:
            // 1. Character.isLetter(c): Phải là chữ cái (bỏ số, ký tự lạ).
            // 2. set.add(c): Thêm vào Set.
            //    -> Nếu chưa có: add() trả về true -> Thêm vào sb.
            //    -> Nếu đã có: add() trả về false -> Bỏ qua.
            if (Character.isLetter(c) && set.add(c)) {
                sb.append(c);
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