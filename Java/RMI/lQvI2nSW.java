import RMI.ByteService;
import java.rmi.registry.LocateRegistry;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [RMI - Byte Service]
 * 1. Kết nối tới RMI Registry tại địa chỉ 203.162.10.109, cổng 1099.
 * 2. Tìm kiếm dịch vụ "RMIByteService".
 * 3. Gọi hàm requestData(...) để nhận về một mảng byte (byte[]).
 * 4. Thực hiện chuyển đổi mảng byte đó thành chuỗi Hex (Hexadecimal String).
 * - Mỗi byte được biểu diễn bằng 2 ký tự hệ 16 (ví dụ: 10 -> "0a").
 * 5. Gửi chuỗi Hex vừa tạo (chuyển lại thành byte[]) về Server qua hàm submitData(...).
 * =========================================================================================
 */

public class lQvI2nSW {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối & Lookup
        // Lưu ý: Bài này dùng LocateRegistry.getRegistry (khác với Naming.lookup)
        ByteService s = (ByteService) LocateRegistry.getRegistry("203.162.10.109", 1099).lookup("RMIByteService");
        
        String sv = "B22DCDT148", q = "lQvI2nSW";

        // 2. Nhận dữ liệu (Mảng byte ban đầu)
        byte[] data = s.requestData(sv, q);

        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        // Dùng StringBuilder để nối chuỗi cho tối ưu hiệu năng
        StringBuilder sb = new StringBuilder();
        
        // Duyệt qua từng byte trong mảng dữ liệu nhận được
        for (byte b : data) {
            // String.format("%02x", b):
            // % : Bắt đầu định dạng
            // 0 : Nếu số có 1 chữ số thì điền thêm số 0 đằng trước (padding)
            // 2 : Độ dài tối thiểu là 2 ký tự
            // x : Chuyển sang hệ Hex (viết thường). Nếu muốn viết hoa dùng 'X'.
            sb.append(String.format("%02x", b));
        }

        // --- KẾT THÚC XỬ LÝ ---

        // 4. Gửi đi 
        // Lưu ý: Server yêu cầu gửi byte[], nên cần đổi chuỗi Hex thành byte[]
        // Ví dụ: Chuỗi "0a" -> gửi đi mảng byte tương ứng với ký tự '0' và 'a'
        s.submitData(sv, q, sb.toString().getBytes());
        
        System.out.println("Hex String: " + sb.toString());
    }
}