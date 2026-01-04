import java.io.*;
import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - Data Processing]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2206.
 * 2. Gửi chuỗi chào hỏi: "MãSV;MãCâuHỏi".
 * 3. Server trả về một chuỗi chứa dãy số nguyên, phân tách bởi dấu phẩy.
 * Ví dụ: "1,2,5,3,7,8,9,2"
 * 4. Client thực hiện thuật toán tìm "Dãy con tăng liên tiếp dài nhất":
 * - Dãy con phải là các phần tử nằm liền kề nhau trong mảng gốc.
 * - Giá trị phần tử sau phải lớn hơn phần tử trước.
 * 5. Gửi kết quả về Server theo định dạng:
 * "Dãy_số_kết_quả;Độ_dài"
 * Ví dụ trên: Dãy dài nhất là 3,7,8,9 -> Gửi: "3,7,8,9;4"
 * =========================================================================================
 */

public class NCZCKULF {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới Server
        Socket s = new Socket("203.162.10.109", 2206);
        
        // Sử dụng InputStream/OutputStream để đọc/ghi dạng byte (thay vì BufferedReader)
        InputStream is = s.getInputStream();
        OutputStream os = s.getOutputStream();
        
        // 2. Gửi mã sinh viên và mã câu hỏi
        // Vì dùng OutputStream nên phải chuyển chuỗi thành mảng byte (.getBytes())
        os.write("B22DCDT148;NCZCKULF".getBytes());
        os.flush();
        
        // 3. Nhận dữ liệu
        byte[] buffer = new byte[2048]; // Tạo bộ đệm 2KB
        int size = is.read(buffer);     // Đọc dữ liệu vào buffer, size là số byte thực tế đọc được
        
        // Chuyển mảng byte thành chuỗi và cắt bỏ khoảng trắng thừa (.trim())
        String data = new String(buffer, 0, size).trim();
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC ---
        
        // Chuyển chuỗi "1,2,3" thành mảng số nguyên [1, 2, 3] dùng Stream API
        int[] arr = Arrays.stream(data.split(",")).mapToInt(Integer::parseInt).toArray();
        
        // Khởi tạo các biến để theo dõi
        int maxLen = 0;      // Độ dài lớn nhất tìm được
        int startIdx = 0;    // Vị trí bắt đầu của dãy lớn nhất
        int curLen = 0;      // Độ dài của dãy hiện tại đang xét
        int curStart = 0;    // Vị trí bắt đầu của dãy hiện tại
        
        for (int i = 0; i < arr.length; i++) {
            // Nếu phần tử hiện tại lớn hơn phần tử trước đó -> Dãy tăng tiếp tục
            if (i > 0 && arr[i] > arr[i - 1]) {
                curLen++;
            } else {
                // Nếu không (nhỏ hơn hoặc bằng, hoặc là phần tử đầu tiên)
                // -> Reset, bắt đầu một dãy tăng mới từ vị trí i
                curLen = 1; 
                curStart = i; 
            }
            
            // Cập nhật kỷ lục nếu dãy hiện tại dài hơn dãy lớn nhất từng thấy
            if (curLen > maxLen) {
                maxLen = curLen; 
                startIdx = curStart; // Lưu lại vị trí bắt đầu để lát nữa in ra
            }
        }
        
        // Tạo chuỗi kết quả từ startIdx với độ dài maxLen
        String subSeq = "";
        for (int i = 0; i < maxLen; i++) {
            // Logic ghép chuỗi: Nếu không phải số đầu tiên thì thêm dấu phẩy
            subSeq += (i == 0 ? "" : ",") + arr[startIdx + i];
        }
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả: "Dãy_số;Độ_dài"
        os.write((subSeq + ";" + maxLen).getBytes());
        
        // Đóng kết nối
        s.close();
    }
}