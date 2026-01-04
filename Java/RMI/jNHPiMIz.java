import RMI.CharacterService;
import java.rmi.registry.LocateRegistry;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [RMI - Character Service]
 * 1. Client kết nối RMI Registry tại địa chỉ 203.162.10.109, cổng 1099.
 * 2. Tìm kiếm dịch vụ "RMICharacterService".
 * 3. Nhận một chuỗi ký tự bất kỳ từ Server qua hàm requestCharacter(...).
 * Ví dụ: "Bananas"
 * 4. Thực hiện thống kê số lần xuất hiện của các ký tự trong chuỗi.
 * - Yêu cầu: Giữ nguyên thứ tự xuất hiện lần đầu của các ký tự.
 * - Định dạng chuỗi kết quả: "<Ký tự><Số lượng><Ký tự><Số lượng>..."
 * 5. Gửi chuỗi kết quả về Server qua hàm submitCharacter(...).
 * =========================================================================================
 */

public class jNHPiMIz {
    public static void main(String[] args) throws Exception {
        // 1 & 2. Kết nối Registry và tìm kiếm dịch vụ
        CharacterService s = (CharacterService) LocateRegistry.getRegistry("203.162.10.109", 1099).lookup("RMICharacterService");
        
        String sv = "B22DCDT148", q = "jNHPiMIz";
        
        // 3. Nhận dữ liệu đầu vào
        String in = s.requestCharacter(sv, q);
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        // Sử dụng LinkedHashMap để lưu: Key là ký tự, Value là số lần xuất hiện.
        // Tại sao dùng LinkedHashMap? -> Để giữ thứ tự chèn (Key nào gặp trước thì in ra trước).
        // Nếu dùng HashMap thường, thứ tự sẽ bị lộn xộn.
        Map<Character, Integer> m = new LinkedHashMap<>();
        
        // Duyệt qua từng ký tự trong chuỗi input
        for (char c : in.toCharArray()) {
            // Hàm merge (Java 8):
            // Nếu key 'c' chưa có -> thêm vào với value là 1.
            // Nếu key 'c' đã có -> lấy value cũ + 1 (Integer::sum).
            m.merge(c, 1, Integer::sum);
        }
        
        // Tạo chuỗi kết quả
        StringBuilder sb = new StringBuilder();
        
        // Duyệt map và nối chuỗi theo định dạng {Ký tự}{Số lượng}
        // Ví dụ: Ký tự 'a' xuất hiện 3 lần -> append("a").append(3) -> "a3"
        m.forEach((k, v) -> sb.append(k).append(v)); 
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả về Server
        s.submitCharacter(sv, q, sb.toString());
        
        System.out.println("Input: " + in);
        System.out.println("Output: " + sb.toString());
    }
}