package UDP; 
import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - String Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2208.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi có định dạng: "RequestId;String1;String2".
 * (Ví dụ: "req123;ABCDE;BD")
 * 4. Client thực hiện xử lý:
 * - Tìm các ký tự xuất hiện trong String1 nhưng KHÔNG xuất hiện trong String2.
 * - Giữ nguyên thứ tự của String1.
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Chuỗi_Kết_Quả".
 * =========================================================================================
 */

public class MA1xgB7G {
    public static void main(String[] args) throws Exception {
        // 1. Tạo Socket và địa chỉ Server
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        // 2. Gửi request ban đầu
        byte[] req = ";B22DCDT148;MA1xgB7G".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu từ Server
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Phân tích dữ liệu nhận được
        // Dùng split(";", 3) để đảm bảo chỉ cắt thành tối đa 3 phần. 
        // Điều này an toàn hơn nếu trong nội dung str2 vô tình có dấu chấm phẩy.
        // parts[0]: RequestId
        // parts[1]: String1 (Chuỗi nguồn)
        // parts[2]: String2 (Chuỗi chứa các ký tự cần loại bỏ)
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";", 3);
        String reqId = parts[0], str1 = parts[1], str2 = parts[2];

        // --- BẮT ĐẦU XỬ LÝ LOGIC ---

        String result = "";
        
        // Duyệt từng ký tự trong chuỗi nguồn (str1)
        for (char c : str1.toCharArray()) {
            
            // Logic: Kiểm tra xem ký tự 'c' có nằm trong str2 hay không?
            // indexOf trả về -1 nghĩa là KHÔNG tìm thấy.
            // -> Nếu không tìm thấy trong str2, nghĩa là nó hợp lệ -> Thêm vào kết quả.
            if (str2.indexOf(c) == -1) {
                result += c;
            }
        }

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server: "RequestId;Result"
        byte[] res = (reqId + ";" + result).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        // Đóng kết nối
        s.close();
    }
}