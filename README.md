# Food App

Ứng dụng xem món ăn Việt Nam: mỗi lần hiển thị một món lớn ở giữa màn hình, hai bên hé lộ món trước/sau để chuyển qua lại. Quanh ảnh món ăn có dải banner chữ cong xoay chậm (dừng khi rê chuột). Click vào món để mở chi tiết với 2 tab: **Nguyên liệu** và **Công thức** (các bước nấu theo thứ tự).

| Phần | Công nghệ |
|---|---|
| Backend | Java 17, Spring Boot, Spring Data JPA, PostgreSQL |
| Frontend | Next.js (App Router), React, Tailwind CSS |

## Cấu trúc

```
food-app/
├── backend/                         Spring Boot (cổng 8080)
│   ├── src/main/java/com/example/food/
│   │   ├── Food.java                Entity món ăn
│   │   ├── FoodRepository.java      Truy vấn, tìm theo tên
│   │   ├── FoodController.java      API /api/foods
│   │   └── BackendApplication.java  Khởi động + dữ liệu mẫu (12 món)
│   ├── src/main/resources/
│   │   ├── application.properties   Cấu hình database, CORS
│   │   └── static/images/           Ảnh món ăn, phục vụ tại /images/...
│   └── .env.example                 Mẫu file chứa mật khẩu database
└── frontend/                        Next.js (cổng 3000)
    └── app/
        ├── page.js                  Toàn bộ giao diện
        └── globals.css              Animation banner xoay
```

## Yêu cầu

- Java 17+ (không cần cài Maven, dự án có sẵn `mvnw`)
- Node.js 20+
- PostgreSQL

## Cài đặt và chạy

**1. Tạo database**

```sql
CREATE DATABASE fooddb;
```

**2. Khai báo mật khẩu PostgreSQL**

Copy `backend/.env.example` thành `backend/.env` rồi điền mật khẩu của user `postgres`:

```
DB_PASSWORD=mat_khau_cua_ban
```

File `.env` đã nằm trong `.gitignore`, không bị đưa lên git.

**3. Chạy backend**

```bash
cd backend
./mvnw spring-boot:run        # Windows CMD/PowerShell: mvnw spring-boot:run
```

Lần chạy đầu tiên, Hibernate tự tạo bảng và thêm 12 món mẫu. Các lần sau dữ liệu mẫu không bị thêm lại.

**4. Chạy frontend** (terminal khác)

```bash
cd frontend
npm install
npm run dev
```

Mở http://localhost:3000

## API

| Method | URL | Mô tả |
|---|---|---|
| GET | `/api/foods` | Lấy toàn bộ món ăn |
| GET | `/api/foods?search=phở` | Tìm theo tên, không phân biệt hoa thường |
| GET | `/images/{file}` | Ảnh món ăn |

Ví dụ phản hồi:

```json
[
  {
    "id": 1,
    "name": "Phở Bò",
    "imageUrl": "/images/pho.jpg",
    "shortDesc": "Nước dùng thanh ngọt, bánh phở mềm",
    "ingredients": ["500g bánh phở", "300g thịt bò thăn", "..."],
    "recipeSteps": ["Chần xương bò qua nước sôi rồi rửa sạch.", "..."]
  }
]
```

`imageUrl` là đường dẫn tương đối tới backend; frontend tự ghép thêm địa chỉ backend.

## Database

Hibernate tạo 3 bảng từ `Food.java`:

| Bảng | Nội dung |
|---|---|
| `food` | `id`, `name`, `image_url`, `short_desc` |
| `food_ingredients` | Nguyên liệu của từng món (`food_id`, `ingredients`, `ingredients_order`) |
| `food_recipe_steps` | Các bước nấu (`food_id`, `recipe_steps`, `recipe_steps_order`) |

Thêm hoặc sửa món trực tiếp trong database (pgAdmin hoặc `psql`). Sửa dữ liệu mẫu trong `BackendApplication.java` chỉ có tác dụng khi bảng `food` còn trống.

## Cấu hình

| Biến | Ở đâu | Mặc định | Dùng để |
|---|---|---|---|
| `DB_PASSWORD` | biến môi trường hoặc `backend/.env` | (bắt buộc) | Mật khẩu PostgreSQL |
| `APP_CORS_ORIGINS` | biến môi trường | `http://localhost:3000` | Địa chỉ frontend được phép gọi API, nhiều địa chỉ cách nhau bằng dấu phẩy |
| `NEXT_PUBLIC_API_URL` | `frontend/.env.local` | `http://localhost:8080` | Địa chỉ backend mà frontend gọi tới |

**Xem trên điện thoại cùng mạng Wi-Fi:** thay `192.168.x.x` bằng IP máy tính (`npm run dev` có in ra).

```powershell
# backend
$env:APP_CORS_ORIGINS="http://localhost:3000,http://192.168.x.x:3000"; ./mvnw spring-boot:run
```

```
# frontend/.env.local
NEXT_PUBLIC_API_URL=http://192.168.x.x:8080
```

## Test

```bash
cd backend
./mvnw test
```

Test chạy trên H2 trong bộ nhớ, không đụng tới database PostgreSQL thật.

## Ảnh

Ảnh món ăn lấy từ Wikimedia Commons (giấy phép Creative Commons). Nguồn từng ảnh: [`backend/src/main/resources/static/images/CREDITS.md`](backend/src/main/resources/static/images/CREDITS.md).
