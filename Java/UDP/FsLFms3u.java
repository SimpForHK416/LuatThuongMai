package UDP;

import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Data Processing]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2207.
 * 2. Gửi gói tin thông báo theo định dạng: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một chuỗi có dạng: "RequestId;Num1,Num2,Num3,..."
 * (Ví dụ: "req123;10,2,5,10,9,2")
 * 4. Client thực hiện xử lý dãy số:
 * - Tìm giá trị lớn thứ 2 (Second Largest).
 * - Tìm giá trị nhỏ thứ 2 (Second Smallest).
 * - Lưu ý: Cần loại bỏ các số trùng nhau trước khi tìm.
 * 5. Gửi kết quả về Server theo định dạng: "RequestId;Số_Lớn_Thứ_2,Số_Nhỏ_Thứ_2".
 * =========================================================================================
 */

public class FsLFms3u {
    public static void main(String[] args) throws Exception {
        // 1. Tạo Socket và địa chỉ đích
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        // 2. Gửi request ban đầu
        // Định dạng yêu cầu: ;StudentCode;QCode
        byte[] req = ";B22DCDT148;FsLFms3u".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu từ Server
        byte[] buf = new byte[1024];
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // Chuyển dữ liệu nhận được thành String
        // parts[0]: RequestId (Mã yêu cầu)
        // parts[1]: Chuỗi các số (Ví dụ: "5,1,9,5,2")
        String[] parts = new String(p.getData(), 0, p.getLength()).trim().split(";");
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC (STREAM API) ---
        
        int[] nums = Arrays.stream(parts[1].split(",")) // Tách chuỗi số bằng dấu phẩy
                           .mapToInt(Integer::parseInt) // Chuyển từng phần tử thành int
                           .distinct()                  // QUAN TRỌNG: Loại bỏ số trùng (10, 10 -> còn một số 10)
                           .sorted()                    // Sắp xếp tăng dần
                           .toArray();                  // Gom lại thành mảng int[]

        // Sau khi sort tăng dần:
        // - Số nhỏ nhất ở index 0 -> Số nhỏ thứ 2 ở index 1
        // - Số lớn nhất ở cuối mảng -> Số lớn thứ 2 ở index [length - 2]
        int max2 = nums[nums.length - 2];
        int min2 = nums[1];

        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả: "RequestId;max2,min2"
        byte[] res = (parts[0] + ";" + max2 + "," + min2).getBytes();
        s.send(new DatagramPacket(res, res.length, ip, port));
        
        // Đóng socket
        s.close();
    }
}