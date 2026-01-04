package UDP.Object;

import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - String Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi có dạng: "RequestId;Chuỗi_văn_bản".
 * (Ví dụ: "req123;Hello World Java Programming")
 * 4. Client thực hiện xử lý:
 * - Tách chuỗi văn bản thành các từ riêng biệt (phân tách bởi khoảng trắng).
 * - Sắp xếp các từ này theo thứ tự từ điển GIẢM DẦN (Reverse Alphabetical Order).
 * - Yêu cầu: Không phân biệt chữ hoa/chữ thường khi so sánh.
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Tu1,Tu2,Tu3..."
 * (Các từ nối với nhau bằng dấu phẩy).
 * =========================================================================================
 */

public class VUStEmFz {
    public static void main(String[] args) throws Exception {
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        // 1. Gửi request
        byte[] req = ";B22DCDT148;VUStEmFz".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 2. Nhận dữ liệu
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 3. Xử lý dữ liệu
        // parts[0] = RequestId
        // parts[1] = Chuỗi văn bản (Ví dụ: "Hello World")
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";", 2);
        
        // Tách chuỗi thành mảng các từ dựa vào khoảng trắng (\\s+)
        String[] words = parts[1].trim().split("\\s+");

        // --- LOGIC SẮP XẾP ---
        
        // Sử dụng Lambda Expression để định nghĩa bộ so sánh (Comparator):
        // (a, b) -> b.compareToIgnoreCase(a)
        // - compareToIgnoreCase: So sánh không phân biệt hoa thường.
        // - b đứng trước a trong hàm compare: Sắp xếp GIẢM DẦN (Z -> A).
        // (Nếu muốn tăng dần A -> Z thì dùng a.compareToIgnoreCase(b)).
        Arrays.sort(words, (a, b) -> b.compareToIgnoreCase(a));

        // --- KẾT THÚC XỬ LÝ ---

        // 4. Gửi kết quả: "requestId;word1,word2,..."
        // String.join(",", words): Nối các phần tử mảng bằng dấu phẩy cực nhanh
        String content = String.join(",", words);
        
        byte[] res = (parts[0] + ";" + content).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        s.close();
    }
}