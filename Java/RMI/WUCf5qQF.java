package RMI;

import RMI.ObjectService;
import RMI.Product;
import java.rmi.registry.*;

/*
 * =========================================================================================
 * ĐỀ BÀI (Yêu cầu bài toán):
 * [RMI - Object Service]
 * 1. Viết chương trình Client kết nối tới RMI Registry tại địa chỉ 203.162.10.109, cổng 1099.
 * 2. Tìm kiếm dịch vụ (Lookup) có tên "RMIObjectService".
 * 3. Gọi phương thức requestObject(String studentCode, String qAlias) để nhận về một đối tượng Product.
 * (Đối tượng Product có các thuộc tính: id, code, importPrice, exportPrice).
 * 4. Thực hiện xử lý nghiệp vụ trên đối tượng Product nhận được:
 * a. Chuẩn hóa thuộc tính 'code': Chuyển toàn bộ thành chữ in hoa (Uppercase).
 * b. Tính toán 'exportPrice' (Giá xuất): Bằng 'importPrice' (Giá nhập) nhân với 1.2 (tăng 20%).
 * c. Yêu cầu làm tròn 'exportPrice' đến 2 chữ số sau dấu phẩy.
 * 5. Gọi phương thức submitObject(...) để gửi đối tượng đã chỉnh sửa trở lại Server.
 * =========================================================================================
 */

public class WUCf5qQF {
    public static void main(String[] args) throws Exception {
        // 1. Kết nối tới RMI Registry (Lưu ý: Bài này dùng LocateRegistry thay vì Naming)
        Registry registry = LocateRegistry.getRegistry("203.162.10.109", 1099);
        
        // 2. Tìm kiếm dịch vụ
        ObjectService service = (ObjectService) registry.lookup("RMIObjectService");
        
        String studentCode = "B22DCDT148", qAlias = "WUCf5qQF";
        
        // 3. Nhận đối tượng Product từ Server
        Product p = (Product) service.requestObject(studentCode, qAlias);
        
        // Kiểm tra null để tránh lỗi NullPointerException
        if (p != null) {
            
            // 4a. Xử lý code: Chuyển thành in hoa
            if (p.getCode() != null) {
                p.setCode(p.getCode().toUpperCase());
            }
            
            // 4b & 4c. Tính giá xuất và làm tròn 2 chữ số thập phân
            // Logic: Giá nhập * 1.2
            double rawExportPrice = p.getImportPrice() * 1.2;
            
            // Mẹo làm tròn 2 chữ số: Nhân 100 -> Làm tròn -> Chia lại cho 100
            // Ví dụ: 12.3456 -> 1234.56 -> 1235 -> 12.35
            double roundedExportPrice = (double) Math.round(rawExportPrice * 100) / 100;
            
            p.setExportPrice(roundedExportPrice);
            
            // 5. Gửi đối tượng đã xử lý về Server
            service.submitObject(studentCode, qAlias, p);
            
            System.out.println("Xử lý xong: Code=" + p.getCode() + ", ExportPrice=" + p.getExportPrice());
        }
    }
}