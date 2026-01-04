import RMI.DataService;
import java.rmi.registry.LocateRegistry;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [RMI - Data Service]
 * 1. Kết nối tới RMI Registry tại địa chỉ 203.162.10.109, cổng 1099.
 * 2. Tìm kiếm dịch vụ "RMIDataService".
 * 3. Gọi hàm requestData(...) để nhận về một số nguyên (int amount) biểu thị số tiền cần đổi.
 * 4. Thực hiện đổi số tiền này thành các đồng xu có mệnh giá: 10, 5, 2, 1.
 * - Yêu cầu: Sử dụng số lượng đồng xu ít nhất (Thuật toán tham lam).
 * 5. Gửi kết quả về Server dưới dạng chuỗi String có định dạng:
 * "{Tổng số đồng xu}; {Danh sách các đồng xu cách nhau bởi dấu phẩy}"
 * Ví dụ: amount = 18 -> 10 + 5 + 2 + 1 -> Kết quả: "4; 10,5,2,1"
 * =========================================================================================
 */

public class np3l2oux {
    public static void main(String[] args) throws Exception {
        // 1 & 2. Kết nối và Lookup dịch vụ
        DataService s = (DataService) LocateRegistry.getRegistry("203.162.10.109", 1099).lookup("RMIDataService");
        
        String sv = "B22DCDT148", q = "np3l2oux";
        
        // 3. Nhận số tiền cần đổi (ép kiểu về int vì requestData trả về Object)
        int amount = (int) s.requestData(sv, q);
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC (GREEDY ALGORITHM) ---
        
        // List để lưu các mệnh giá đã đổi được
        List<String> list = new ArrayList<>();
        
        // Mảng các mệnh giá tiền cho phép: 10, 5, 2, 1
        // (Quan trọng: Phải sắp xếp từ LỚN xuống BÉ để thuật toán tham lam chạy đúng)
        int[] coins = {10, 5, 2, 1};
        
        // Duyệt qua từng mệnh giá (Ưu tiên mệnh giá lớn trước)
        for (int coin : coins) {
            // Trong khi số tiền còn lại (amount) vẫn lớn hơn hoặc bằng mệnh giá hiện tại
            while (amount >= coin) {
                amount -= coin;       // Trừ đi số tiền
                list.add(coin + "");  // Lưu mệnh giá đó vào danh sách
            }
        }
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Tạo chuỗi kết quả và gửi đi
        // list.size(): Tổng số đồng xu
        // String.join(",", list): Nối các phần tử trong list bằng dấu phẩy
        String result = list.size() + "; " + String.join(",", list);
        
        s.submitData(sv, q, result);
        
        System.out.println("Result: " + result);
    }
}