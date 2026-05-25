# BT1 - Kiem tra Web Service hot products

## Phan 1 - Phan tich logic

Client khong phan tich duoc du lieu vi controller dang tra ve `String` bang `products.toString()`, khong phai JSON hop le.

`List.toString()` chi goi `toString()` cua tung object Java. Neu `Product` khong override `toString()`, ket qua thuong co dang:

```text
[com.re.bt1.ProductController$Product@1a2b3c]
```

Day la chuoi bieu dien object trong JVM, khong co cau truc JSON nhu key/value, khong co format on dinh de client parse. Neu endpoint loi hoac URL khong dung, client con co the nhan HTML cua trang loi thay vi JSON.

Nguyen nhan goc re la API da ep danh sach san pham thanh chuoi thu cong. Voi `@RestController`, Spring Boot co the dung Jackson de tu dong serialize object Java thanh JSON, nhung dieu nay chi dung khi method tra ve object/list object truc tiep.

## Phan 2 - Thuc thi

Controller duoc chuan hoa:

- Base URL: `/api/v1/products`
- Endpoint: `GET /api/v1/products/hot`
- Kieu tra ve: `List<Product>`

Chay project:

```bash
./gradlew bootRun
```

Kiem thu:

```bash
curl http://localhost:8080/api/v1/products/hot
```

Ket qua JSON mong doi:

```json
[
  {
    "id": "HP001",
    "name": "Ao thun 'Code is Life'",
    "price": 199000.0
  },
  {
    "id": "HP002",
    "name": "Moc khoa 'Bug Free'",
    "price": 99000.0
  }
]
```
