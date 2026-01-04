import java.io.*;
import java.net.*;
import java.util.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [TCP Socket - Dynamic Programming]
 * 1. Client kết nối tới Server tại địa chỉ 203.162.10.109, cổng 2206.
 * 2. Gửi chuỗi chào hỏi: "MãSV;MãCâuHỏi".
 * 3. Server trả về một chuỗi các số nguyên, ngăn cách bởi dấu phẩy.
 * Ví dụ: "10, 22, 9, 33, 21, 50, 41, 60"
 * 4. Client thực hiện tìm "Dãy con tăng dài nhất" (Longest Increasing Subsequence - LIS).
 * - Dãy con không nhất thiết phải liên tiếp (ví dụ: lấy số ở vị trí 1 rồi lấy số ở vị trí 5).
 * - Các phần tử phải tăng dần.
 * 5. Gửi kết quả về Server theo định dạng:
 * "Các_phần_tử_của_dãy;Độ_dài"
 * Ví dụ trên: Dãy dài nhất là 10, 22, 33, 50, 60 -> Gửi: "10,22,33,50,60;5"
 * =========================================================================================
 */

public class OeKSfYjR {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối Server
        Socket s = new Socket("203.162.10.109", 2206);
        OutputStream os = s.getOutputStream();
        InputStream is = s.getInputStream();
        
        // 2. Gửi thông tin sinh viên
        os.write("B22DCDT148;OeKSfYjR".getBytes());
        os.flush();
        
        // 3. Nhận dữ liệu
        byte[] buf = new byte[4096];
        int readBytes = is.read(buf);
        String receivedData = new String(buf, 0, readBytes).trim();
        
        // Chuyển chuỗi nhận được thành mảng số nguyên
        String[] sNum = receivedData.split(",");
        int n = sNum.length;
        int[] a = new int[n];      // Mảng chứa dữ liệu đề bài
        int[] dp = new int[n];     // Mảng quy hoạch động: dp[i] là độ dài LIS kết thúc tại i
        
        int maxLen = 0; // Độ dài lớn nhất tìm được
        
        // --- BẮT ĐẦU XỬ LÝ LOGIC (QUY HOẠCH ĐỘNG) ---
        
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(sNum[i].trim());
            dp[i] = 1; // Mặc định dãy con chỉ chứa chính nó thì độ dài là 1
            
            // Duyệt lại các phần tử đứng trước i (từ 0 đến i-1)
            for (int j = 0; j < i; j++) {
                // Nếu a[i] lớn hơn a[j], tức là có thể nối a[i] vào sau a[j]
                // để tạo thành dãy tăng dài hơn
                if (a[i] > a[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            // Cập nhật độ dài lớn nhất toàn cục
            maxLen = Math.max(maxLen, dp[i]);
        }
        
        // --- TRUY VẾT ĐỂ TÌM LẠI DÃY SỐ (RECONSTRUCTION) ---
        
        List<String> res = new ArrayList<>();
        int currLen = maxLen;          // Bắt đầu tìm từ độ dài lớn nhất
        int lastVal = Integer.MAX_VALUE; // Giá trị phần tử vừa thêm vào kết quả (để đảm bảo tính tăng dần khi đi ngược)
        
        // Duyệt ngược từ cuối mảng về đầu
        for (int i = n - 1; i >= 0; i--) {
            // Nếu phần tử tại i có độ dài dp đúng bằng độ dài đang cần tìm (currLen)
            // VÀ giá trị của nó nhỏ hơn phần tử đứng sau nó trong dãy kết quả (lastVal)
            if (dp[i] == currLen && a[i] < lastVal) {
                
                res.add(0, a[i] + ""); // Chèn vào ĐẦU danh sách (vì đang duyệt ngược)
                
                lastVal = a[i]; // Cập nhật lại giá trị vừa chọn
                currLen--;      // Giảm độ dài cần tìm xuống 1
            }
        }
        
        // --- KẾT THÚC XỬ LÝ ---

        // 5. Gửi kết quả: "Dãy_số;Độ_dài"
        String response = String.join(",", res) + ";" + maxLen;
        os.write(response.getBytes());
        os.flush();
        
        s.close();
    }
}