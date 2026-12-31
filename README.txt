================================================================
LỊCH VẠN NIÊN MIỀN TÂY — PHIÊN BẢN v2.6.0 (MT-20261231)
Copyright © Mr. Nghi - Linh Kiện Pin Tháp Mười
Hotline / Zalo: 0937915712 | Website: linhkienpinthapmuoi.io.vn
================================================================

1. CẤU TRÚC GÓI FILE ZIP
- index.html                              : Tệp chính của ứng dụng (chạy Web / PWA / WebView APK)
- lich_van_nien_mien_tay.html             : Bản sao độc lập để mở trực tiếp trên trình duyệt
- manifest.json                           : Cấu hình cài đặt PWA (Thêm vào màn hình chính)
- sw.js                                   : Service Worker hỗ trợ lưu đệm chạy offline
- android_bridge/MainActivity_Bridge.java : Mã Java cầu nối đọc Android ID thật & ghim Widget khi đóng gói APK
- README.txt                              : Hướng dẫn sử dụng & đóng gói

2. CÁCH CHẠY NGAY TRÊN MÁY TÍNH / ĐIỆN THOẠI
- Giải nén file ZIP.
- Mở trực tiếp tệp `index.html` (hoặc `lich_van_nien_mien_tay.html`) bằng Chrome / Edge / Safari.
- Để chạy PWA đầy đủ (offline + cài ra màn hình chính): đưa toàn bộ thư mục lên hosting HTTPS (ví dụ linhkienpinthapmuoi.io.vn hoặc GitHub Pages / Cloudflare Pages).

3. CÁCH ĐÓNG GÓI FILE APK (ANDROID STUDIO)
- Chép `index.html`, `manifest.json`, `sw.js` vào thư mục:
  `app/src/main/assets/www/`
- Dùng mã mẫu trong `android_bridge/MainActivity_Bridge.java` để gắn `Android.getDeviceId()` (đọc trực tiếp `Settings.Secure.ANDROID_ID` thật của máy, không dùng mã ảo) và `Android.pinWidget(widgetId)`.
- Bật quyền `<uses-permission android:name="android.permission.INTERNET" />` trong `AndroidManifest.xml` để cập nhật Thời Tiết Open-Meteo trực tiếp.

4. MỞ BẢNG QUẢN TRỊ ADMIN (TẠO KEY PRO)
- Vào tab **Cài đặt**, chạm nhanh **4 lần liên tiếp vào biểu tượng logo 🌿** ở thẻ trên cùng để mở Bảng Quản Trị Admin (bật/tắt Pro thử nghiệm và tạo Key Pro 1 Năm / Vĩnh Viễn theo Mã thiết bị thật của khách hàng).
