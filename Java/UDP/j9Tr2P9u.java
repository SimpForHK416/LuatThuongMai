import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Data Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi chứa một số nguyên dương lớn.
 * Định dạng: "RequestId;Chuỗi_Số"
 * (Ví dụ: "req123;123456")
 * 4. Client thực hiện tính toán:
 * - Tính tổng các chữ số cấu thành nên số đó.
 * (Ví dụ: 123456 -> 1 + 2 + 3 + 4 + 5 + 6 = 21).
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Tổng".
 * =========================================================================================
 */

public class j9Tr2P9u {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo kết nối UDP
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        // 2. Gửi request
        byte[] req = ";B22DCDT148;j9Tr2P9u".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu từ Server
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Phân tích dữ liệu
        // parts[0]: RequestId
        // parts[1]: Chuỗi số (Ví dụ "12345")
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";");
        
        // --- LOGIC TÍNH TỔNG CÁC CHỮ SỐ ---
        
        int sum = 0;
        
        // Duyệt qua từng ký tự trong chuỗi số
        for (char c : parts[1].toCharArray()) {
            // Mẹo xử lý ASCII:
            // Ký tự số trong bảng ASCII: '0' = 48, '1' = 49, '2' = 50...
            // Muốn chuyển ký tự '5' thành số 5, ta lấy '5' - '0' (tức là 53 - 48 = 5).
            // Cách này nhanh hơn dùng Integer.parseInt(String.valueOf(c)) rất nhiều.
            sum += c - '0'; 
        }

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server: "RequestId;Sum"
        byte[] res = (parts[0] + ";" + sum).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        s.close();
    }
}