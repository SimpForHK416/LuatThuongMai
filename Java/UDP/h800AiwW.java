package UDP.Datatype;

import java.net.*;
import java.util.Arrays;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Data Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Gửi thông điệp: ";MãSV;MãCâuHỏi".
 * 3. Server trả về một chuỗi chứa dãy số nguyên phân tách bởi dấu phẩy.
 * Định dạng: "RequestId;num1,num2,num3,..."
 * (Ví dụ: "req123;50,10,99,5")
 * 4. Client thực hiện xử lý:
 * - Tìm giá trị Lớn nhất (Max) trong dãy số.
 * - Tìm giá trị Nhỏ nhất (Min) trong dãy số.
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Max,Min".
 * (Lưu ý thứ tự: Max trước, Min sau).
 * =========================================================================================
 */

public class h800AiwW {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo Socket và địa chỉ
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        // 2. Gửi request
        byte[] req = ";B22DCDT148;h800AiwW".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // 4. Xử lý dữ liệu
        // parts[0]: RequestId
        // parts[1]: Chuỗi số (Ví dụ: "10,5,2,8")
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";");
        
        // --- LOGIC TÌM MIN/MAX (Dùng Sorting) ---
        
        // Cách nhanh nhất để tìm Min/Max là Sắp xếp mảng tăng dần.
        // - Min sẽ nằm ở đầu mảng (Index 0).
        // - Max sẽ nằm ở cuối mảng (Index Length - 1).
        
        int[] nums = Arrays.stream(parts[1].split(",")) // Tách chuỗi bằng dấu phẩy
                           .mapToInt(Integer::parseInt) // Chuyển String thành int
                           .sorted()                    // Sắp xếp tăng dần (Ascending)
                           .toArray();                  // Gom về mảng int[]

        // Lấy kết quả sau khi đã sort
        int min = nums[0];                  // Phần tử đầu tiên (Bé nhất)
        int max = nums[nums.length - 1];    // Phần tử cuối cùng (Lớn nhất)

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server
        // Đề bài yêu cầu gửi: Max,Min (Max trước, Min sau)
        String content = parts[0] + ";" + max + "," + min;
        
        byte[] res = content.getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        s.close();
    }
}