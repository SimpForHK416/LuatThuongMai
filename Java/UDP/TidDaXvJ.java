package UDP.Datatype;

import java.net.*;
import java.math.BigInteger;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Big Number Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi chứa 2 số nguyên rất lớn, phân tách bởi dấu chấm phẩy.
 * Định dạng: "RequestId;NumberA;NumberB"
 * (Ví dụ: "req123;12345678901234567890;98765432109876543210")
 * 4. Client thực hiện tính toán:
 * - Tính Tổng (Sum): A + B
 * - Tính Hiệu (Difference): A - B
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Tổng,Hiệu".
 * =========================================================================================
 */

public class TidDaXvJ {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo Socket và địa chỉ Server
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        // 2. Gửi request ban đầu
        byte[] req = ";B22DCDT148;TidDaXvJ".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu từ Server
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Phân tích dữ liệu
        // Chuỗi nhận được: "requestId;A;B"
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";");
        String reqId = parts[0]; // Request ID
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC (BIG INTEGER) ---
        
        // Vì số rất lớn (vượt quá giới hạn của long) nên phải dùng BigInteger.
        // BigInteger nhận tham số là String.
        BigInteger a = new BigInteger(parts[1]); 
        BigInteger b = new BigInteger(parts[2]);

        // Thực hiện tính toán bằng các phương thức của BigInteger (không dùng +, - thông thường được)
        // a.add(b)      -> Cộng
        // a.subtract(b) -> Trừ
        BigInteger sum = a.add(b);
        BigInteger diff = a.subtract(b);
        
        // Tạo chuỗi kết quả: "reqId;sum,diff"
        String res = reqId + ";" + sum + "," + diff;
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server
        byte[] data = res.getBytes();
        s.send(new DatagramPacket(data, data.length, ip, port));
        
        // Đóng kết nối
        s.close();
    }
}