package UDP.Object;

import java.net.*;
import java.util.*;
import java.util.stream.Collectors;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - String Standardization]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi văn bản chưa chuẩn hóa (lộn xộn hoa thường, nhiều khoảng trắng).
 * (Ví dụ: "req123;  hELLo   woRLD  jaVa  ")
 * 4. Client thực hiện chuẩn hóa chuỗi theo quy tắc:
 * - Loại bỏ khoảng trắng thừa ở đầu, cuối và giữa các từ.
 * - Chuyển đổi thành dạng "Title Case" (Viết hoa chữ cái đầu mỗi từ, còn lại viết thường).
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Chuỗi_Đã_Chuẩn_Hóa".
 * (Ví dụ kết quả: "req123;Hello World Java")
 * =========================================================================================
 */

public class hgBDswhl {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo kết nối
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        // 2. Gửi request
        byte[] req = ";B22DCDT148;hgBDswhl".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Xử lý dữ liệu
        // Tách RequestId và phần nội dung chuỗi cần xử lý
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";", 2);
        
        // --- LOGIC CHUẨN HÓA CHUỖI (STREAM API) ---
        
        // Bước 1: parts[1].toLowerCase() -> Chuyển toàn bộ về chữ thường trước (hELLo -> hello)
        // Bước 2: .trim() -> Cắt khoảng trắng đầu cuối
        // Bước 3: .split("\\s+") -> Cắt chuỗi thành mảng các từ, loại bỏ khoảng trắng thừa ở giữa
        String processed = Arrays.stream(parts[1].toLowerCase().trim().split("\\s+"))
                // Bước 4: Duyệt qua từng từ (biến w) để xử lý
                .map(w -> Character.toUpperCase(w.charAt(0)) + w.substring(1)) // Viết hoa chữ cái đầu + nối phần còn lại
                // Bước 5: Gom lại thành 1 chuỗi, ngăn cách bởi dấu cách đơn
                .collect(Collectors.joining(" "));

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server
        byte[] res = (parts[0] + ";" + processed).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        s.close();
    }
}