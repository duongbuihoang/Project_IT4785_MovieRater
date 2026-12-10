# MovieRater - Android App Đánh Giá & Review Phim (Full Kotlin)

Ứng dụng Android đánh giá phim hiện đại được viết **100% bằng Kotlin**, áp dụng kiến trúc **Clean Architecture + MVVM**, giao diện hoàn toàn bằng **Jetpack Compose (Material 3)**, backend kết nối trực tiếp với **The Movie Database (TMDB) REST API**.

---

## 🚀 Công Nghệ & Thư Viện Sử Dụng

- **Ngôn ngữ**: 100% Kotlin
- **UI Toolkit**: Jetpack Compose + Material 3 (Dark Theme chuẩn Netflix/IMDb)
- **Kiến trúc**: MVVM + Clean Architecture (Data, Domain, Presentation)
- **Dependency Injection**: Dagger Hilt
- **Network / API**: Retrofit 2 + OkHttp 3 + Gson Converter + HttpLoggingInterceptor
- **Asynchronous**: Coroutines + Kotlin Flow (Reactive State)
- **Local Database**: Room DB (lưu danh sách Yêu thích / Watchlist & các bài đánh giá / review của người dùng)
- **Image Loading**: Coil Compose (load ảnh poster, backdrop, avatar diễn viên mượt mà có cache)
- **Navigation**: Jetpack Navigation Compose

---

## 🌟 Các Tính Năng Chính

1. **Trang Chủ (Home)**:
   - Tab chuyển đổi danh mục: *Phổ biến (Popular)*, *Đánh giá cao (Top Rated)*, *Đang chiếu (Now Playing)*, *Sắp ra mắt (Upcoming)*.
   - Lưới phim hiển thị poster chất lượng cao, tên phim và điểm vote.
2. **Tìm Kiếm Phim (Search)**:
   - Tìm kiếm realtime theo tên phim có kỹ thuật Debounce (400ms) để tối ưu lượt gọi API.
3. **Chi Tiết Phim (Movie Detail)**:
   - Backdrop phim full màn hình kèm gradient nghệ thuật.
   - Điểm số TMDB, năm phát hành, thời lượng, danh sách thể loại (Genre chips).
   - Tóm tắt nội dung phim (Overview).
   - Xem Trailer phim (mở trực tiếp video YouTube qua Intent).
   - Danh sách diễn viên (Cast list cuộn ngang).
   - Danh sách phim tương tự gợi ý (Similar Movies).
4. **Đánh Giá & Viết Review (Local Rating & Review)**:
   - Đánh giá theo số sao (1 đến 5 sao) và viết nhận xét chi tiết.
   - Lưu trữ an toàn trong Room Database. Hỗ trợ chỉnh sửa và xóa đánh giá.
5. **Danh Sách Yêu Thích (Watchlist)**:
   - Nút thả tim lưu phim vào danh sách xem sau (Room DB).
   - Quản lý và xóa nhanh phim khỏi Watchlist.
6. **Màn Hình Đánh Giá Của Tôi (My Reviews)**:
   - Quản lý toàn bộ danh sách các phim bạn đã từng đánh giá.
7. **Hồ Sơ (Profile)**:
   - Thông tin ứng dụng, trạng thái tài khoản và nguồn cấp dữ liệu TMDB.

---

## 🔑 Cấu Hình TMDB API Key

Để ứng dụng tải được dữ liệu phim thật từ TMDB:

1. Đăng ký tài khoản miễn phí tại: [The Movie Database (TMDB)](https://www.themoviedb.org/).
2. Vào **Settings -> API -> Create** để nhận **API Key (v3 auth)** (dạng chuỗi 32 ký tự).
3. Mở file [d:\MovieRater\app\build.gradle.kts](file:///d:/MovieRater/app/build.gradle.kts), tìm dòng:
   ```kotlin
   buildConfigField("String", "TMDB_API_KEY", "\"YOUR_TMDB_API_KEY_HERE\"")
   ```
   Thay `"YOUR_TMDB_API_KEY_HERE"` bằng key của bạn (ví dụ: `"4f8e...fa2"`).
4. **Sync Project with Gradle Files** trong Android Studio.

---

## 📁 Cấu Trúc Dự Án (Clean Architecture)

```
d:\MovieRater\
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/movieRater/app/
│   │   │   ├── MovieRaterApp.kt         # Hilt Application
│   │   │   ├── MainActivity.kt          # Single Activity Compose Entry
│   │   │   ├── di/                      # Hilt Module (Retrofit, Room, Repo)
│   │   │   ├── data/
│   │   │   │   ├── remote/api & dto/    # TMDB ApiService, Models, Interceptor
│   │   │   │   ├── local/dao & entity/  # Room Database, Favorites & Reviews
│   │   │   │   └── repository/          # Repository Implementation
│   │   │   ├── domain/
│   │   │   │   ├── model/               # Pure Kotlin Domain Models
│   │   │   │   ├── repository/          # Repository Interface
│   │   │   │   └── usecase/             # Business Logic Use Cases
│   │   │   └── presentation/
│   │   │       ├── navigation/          # Compose Bottom Bar & Routes
│   │   │       ├── theme/               # Dark Theme, Colors, Typography
│   │   │       └── ui/
│   │   │           ├── home/            # HomeScreen + HomeViewModel
│   │   │           ├── search/          # SearchScreen + SearchViewModel
│   │   │           ├── detail/          # MovieDetailScreen + ViewModel
│   │   │           ├── watchlist/       # WatchlistScreen + ViewModel
│   │   │           ├── review/          # MyReviewsScreen + ViewModel
│   │   │           ├── profile/         # ProfileScreen
│   │   │           └── common/          # Loading, Error, RatingBar
│   │   └── res/                         # Strings, Drawables, Launcher Icons
│   └── build.gradle.kts
├── gradle/libs.versions.toml             # Gradle Version Catalog
└── build.gradle.kts
```

---

## 🛠 Hướng Dẫn Mở & Chạy Dự Án

1. Mở **Android Studio** (Hedgehog, Iguana, Jellyfish hoặc Koala trở lên).
2. Chọn **Open** -> Chọn thư mục `D:\MovieRater`.
3. Đợi Android Studio và Gradle tải xong dependencies (Sync Gradle).
4. Cập nhật TMDB API Key như hướng dẫn ở trên.
5. Chọn máy ảo (Emulator) hoặc cắm thiết bị thật (bật USB Debugging), nhấn **Run 'app'** (`Shift + F10`).
