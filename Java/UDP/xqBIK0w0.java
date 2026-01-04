package UDP; // Nếu file này nằm trong package UDP

import java.io.*;
import java.net.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [UDP Socket - Object Processing with Header]
 * 1. Client kết nối tới Server UDP tại địa chỉ 203.162.10.109, cổng 2209.
 * 2. Gửi thông điệp chào hỏi: ";MãSV;MãCâuHỏi".
 * 3. Server gửi về một gói tin (DatagramPacket) có cấu trúc đặc biệt:
 * - 8 byte đầu tiên: Chứa Request ID (Chuỗi định danh phiên làm việc).
 * - Các byte còn lại: Chứa một đối tượng Product đã được tuần tự hóa (Serialized).
 * - Đối tượng Product có thuộc tính: id (String), name (String), quantity (int).
 * 4. Client thực hiện xử lý:
 * - Đọc Request ID (8 byte đầu) để lát nữa gửi lại.
 * - Deserialization (Giải tuần tự) phần còn lại để lấy đối tượng Product.
 * - Xử lý Name: Hoán đổi từ đầu tiên và từ cuối cùng của tên.
 * - Xử lý Quantity: Đảo ngược các chữ số của số lượng (Ví dụ: 123 -> 321).
 * 5. Gửi kết quả về Server theo đúng cấu trúc cũ:
 * [8 byte Request ID cũ] + [Object Product đã sửa]
 * =========================================================================================
 */

public class xqBIK0w0 {
    public static void main(String[] args) throws Exception {
        // 1. Khởi tạo Socket
        DatagramSocket s = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        // 2. Gửi request
        byte[] req = ";B22DCDT148;xqBIK0w0".getBytes();
        s.send(new DatagramPacket(req, req.length, ip, port));

        // 3. Nhận dữ liệu
        byte[] buf = new byte[2048]; // Buffer phải đủ lớn để chứa cả ID và Object
        DatagramPacket p = new DatagramPacket(buf, buf.length);
        s.receive(p);

        // --- BƯỚC 1: TÁCH DỮ LIỆU (QUAN TRỌNG) ---
        
        // Cấu trúc gói tin: [RequestId (8 bytes)] [Object Data (còn lại)]
        // ByteArrayInputStream giúp đọc dữ liệu từ mảng byte.
        // - p.getData(): Mảng byte nhận được.
        // - 8: Offset (Bắt đầu đọc từ vị trí thứ 8, bỏ qua 8 byte đầu là RequestId).
        // - p.getLength() - 8: Độ dài phần dữ liệu Object.
        ByteArrayInputStream bais = new ByteArrayInputStream(p.getData(), 8, p.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bais);
        
        // Đọc đối tượng Product từ luồng
        Product prod = (Product) ois.readObject();

        // --- BƯỚC 2: XỬ LÝ LOGIC ---
        
        // A. Xử lý Tên: Hoán đổi đầu cuối
        String[] w = prod.getName().trim().split("\\s+");
        if (w.length > 1) {
            String tmp = w[0]; 
            w[0] = w[w.length - 1]; 
            w[w.length - 1] = tmp;
            prod.setName(String.join(" ", w));
        }
        
        // B. Xử lý Số lượng: Đảo ngược
        // prod.getQuantity() + "" -> Biến int thành String
        // StringBuilder().reverse() -> Đảo ngược chuỗi
        // Integer.parseInt -> Biến lại thành int
        prod.setQuantity(Integer.parseInt(new StringBuilder(prod.getQuantity() + "").reverse().toString()));

        // --- BƯỚC 3: ĐÓNG GÓI DỮ LIỆU ĐỂ GỬI (QUAN TRỌNG) ---

        // ByteArrayOutputStream dùng để ghi dữ liệu vào mảng byte
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        // 1. Ghi lại 8 byte Request ID ban đầu vào luồng đầu ra
        // Lấy từ p.getData(), bắt đầu từ 0, độ dài 8
        baos.write(p.getData(), 0, 8); 
        
        // 2. Ghi Object Product đã sửa vào luồng đầu ra (nối tiếp sau 8 byte kia)
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(prod);
        
        // Lưu ý: ObjectOutputStream có thể ghi thêm header riêng của Java Serialization,
        // nhưng ByteArrayOutputStream sẽ lo việc gộp tất cả lại.
        
        // 3. Chuyển toàn bộ dữ liệu trong baos thành mảng byte để gửi
        byte[] sendData = baos.toByteArray();
        
        s.send(new DatagramPacket(sendData, sendData.length, ip, port));
        
        s.close();
    }
}