# Ex04 - Session vs JWT Authentication Demo

Spring Boot demo theo SRS de so sanh Session-based Authentication va JWT trong boi canh Blockchain Explorer.

## Cau truc package

- `springboot.ex04.user`: domain nguoi dung dung chung (`AppUser`, `Role`, repository/service)
- `springboot.ex04.auth.common`: DTO va xu ly loi dung chung
- `springboot.ex04.auth.session`: luong dang nhap bang session (`/api/session/**`)
- `springboot.ex04.auth.jwt`: luong dang nhap bang JWT (`/api/jwt/**`)
- `springboot.ex04.compare`: endpoint xuat bang so sanh va de xuat (`/api/compare/**`)

## Tai khoan demo

- `explorer_user` / `user123`
- `explorer_admin` / `admin123`

## API chinh

- `POST /api/session/login`
- `GET /api/session/me`
- `POST /api/session/logout`
- `POST /api/jwt/login`
- `GET /api/jwt/me`
- `GET /api/compare/matrix`
- `GET /api/compare/report`

## Chay nhanh

```powershell
./gradlew.bat test
./gradlew.bat bootRun
```

Sau do goi API bang Postman/curl de kiem tra hai co che xac thuc.

## Bao cao

- File bao cao hoan chinh: `REPORT.md`

