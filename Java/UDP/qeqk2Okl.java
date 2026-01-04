package UDP.Datatype;

import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Data Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi chứa dãy số nguyên, phân tách bởi dấu phẩy.
 * Định dạng: "RequestId;num1,num2,num3,..."
 * (Ví dụ: "req123;5,1,9,20,3")
 * 4. Client thực hiện xử lý:
 * - Tìm giá trị lớn nhất (Max).
 * - Tìm giá trị nhỏ nhất (Min).
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Max,Min".
 * =========================================================================================
 */

public class qeqk2Okl {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo Socket
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        // 2. Gửi request
        byte[] req = ";B22DCDT148;qeqk2Okl".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Phân tích dữ liệu nhận được
        // split(";", 2): Chỉ tách thành 2 phần (RequestId và Chuỗi số)
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";", 2);
        
        // --- LOGIC XỬ LÝ ---
        
        // Sử dụng Stream API để:
        // 1. Tách chuỗi số bằng dấu phẩy.
        // 2. Chuyển đổi sang kiểu int.
        // 3. Sắp xếp tăng dần (Sorted Ascending).
        int[] nums = Arrays.stream(parts[1].trim().split(","))
                           .mapToInt(Integer::parseInt)
                           .sorted()
                           .toArray();

        // Sau khi sort:
        // - Số nhỏ nhất (Min) nằm ở vị trí đầu tiên: nums[0]
        // - Số lớn nhất (Max) nằm ở vị trí cuối cùng: nums[nums.length - 1]
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả: "RequestId;Max,Min"
        byte[] res = (parts[0] + ";" + nums[nums.length - 1] + "," + nums[0]).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        // Đóng kết nối
        s.close();
    }
}