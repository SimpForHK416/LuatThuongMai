import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - String Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi có định dạng: "RequestId;String1;String2".
 * (Ví dụ: "req123;Hello World;World")
 * 4. Client thực hiện xử lý:
 * - Tìm các ký tự xuất hiện trong String1 nhưng KHÔNG xuất hiện trong String2.
 * - Giữ nguyên thứ tự xuất hiện của chúng trong String1.
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Chuỗi_Kết_Quả".
 * =========================================================================================
 */

public class JOYAzYP0 {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo Socket và địa chỉ Server
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        // 2. Gửi request ban đầu
        byte[] req = ";B22DCDT148;JOYAzYP0".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu từ Server
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);
        
        // Phân tích dữ liệu nhận được
        // Chuỗi nhận được có dạng: "requestId;str1;str2"
        String[] parts = new String(p.getData(), 0, p.getLength()).split(";");
        String requestId = parts[0]; // Lưu lại ID để gửi phản hồi
        String str1 = parts[1];      // Chuỗi gốc
        String str2 = parts[2];      // Chuỗi các ký tự cần loại bỏ

        // --- BẮT ĐẦU XỬ LÝ LOGIC ---

        String res = "";
        
        // Duyệt qua từng ký tự của chuỗi thứ nhất (str1)
        for (char c : str1.toCharArray()) {
            
            // Hàm str2.indexOf(c):
            // - Trả về vị trí của ký tự c trong str2 nếu tìm thấy.
            // - Trả về -1 nếu KHÔNG tìm thấy.
            
            // Logic: Nếu ký tự c KHÔNG nằm trong str2 -> Thì giữ lại (thêm vào res)
            if (str2.indexOf(c) == -1) {
                res += c;
            }
        }

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server: "RequestId;Result"
        byte[] ans = (parts[0] + ";" + res).getBytes();
        s.send(new DatagramPacket(ans, ans.length, ip, port));
        
        // Đóng kết nối
        s.close();
    }
}