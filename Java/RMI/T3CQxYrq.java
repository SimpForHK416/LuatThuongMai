package RMI;

import java.rmi.Naming;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [RMI - Byte Service]
 * * 1. Viết chương trình Client thực hiện kết nối tới RMI Server tại địa chỉ:
 * rmi://203.162.10.109/RMIByteService
 * * 2. Gọi phương thức requestData(String studentCode, String qCode) từ Interface ByteService 
 * để nhận về dữ liệu là một mảng byte (byte[]).
 * * 3. Thực hiện mã hóa mảng byte nhận được theo quy tắc sau:
 * - Xác định giá trị dịch chuyển (shift) bằng chính độ dài (length) của mảng dữ liệu.
 * - Mỗi phần tử trong mảng kết quả được tính bằng công thức:
 * encodedByte[i] = receivedByte[i] + shift
 * (Lưu ý: Phép cộng có thể làm tràn kiểu byte, cần ép kiểu về byte).
 * * 4. Gọi phương thức submitData(String studentCode, String qCode, byte[] data) 
 * để gửi mảng dữ liệu đã mã hóa trở lại Server.
 * =========================================================================================
 */

public class T3CQxYrq {
    public static void main(String[] args) {
        // Thông tin sinh viên và mã câu hỏi
        String studentCode = "B22DCDT148";
        String qCode = "T3CQxYrq";
        
        // Địa chỉ của RMI Server (Endpoint)
        String RMI_URL = "rmi://203.162.10.109/RMIByteService";

        try {
            // 1. Tìm kiếm và kết nối tới đối tượng RMI từ Registry
            // Ép kiểu về Interface ByteService (Interface này Client phải có sẵn giống Server)
            ByteService service = (ByteService) Naming.lookup(RMI_URL);

            // 2. Gọi hàm requestData để lấy mảng byte từ Server
            byte[] receivedData = service.requestData(studentCode, qCode);

            // --- BẮT ĐẦU XỬ LÝ LOGIC (MÃ HÓA) ---
            
            // Quy tắc đề bài: Giá trị dịch (shift) = Độ dài của mảng
            int shift = receivedData.length; 
            
            // Tạo mảng mới để chứa kết quả sau khi mã hóa (độ dài bằng mảng cũ)
            byte[] encodedData = new byte[shift];
            
            // Duyệt qua từng phần tử của mảng nhận được
            for (int i = 0; i < receivedData.length; i++) {
                // 3. Thực hiện công thức: Phần tử mới = Phần tử cũ + Độ dài mảng
                // Cần ép kiểu (byte) vì phép cộng trong Java trả về int, mà mảng là byte
                encodedData[i] = (byte) (receivedData[i] + shift);
            }

            // --- KẾT THÚC XỬ LÝ ---

            // 4. Gửi mảng đã xử lý quay lại Server
            service.submitData(studentCode, qCode, encodedData);
            
            System.out.println("Đã gửi dữ liệu thành công!");

        } catch (Exception e) {
            // In ra lỗi nếu kết nối hoặc xử lý thất bại
            e.printStackTrace();
        }
    }
}