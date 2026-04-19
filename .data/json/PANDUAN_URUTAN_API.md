# Panduan Urutan Penggunaan API

Ikuti urutan ini agar tidak error karena dependency antar data.

---

## Urutan 1 — Buat Category (WAJIB PERTAMA)
**POST** `http://localhost:8080/api/categories`
```json
// create_category_request.json
{
    "name": "Elektronik"
}
```
Catat `id` dari response (misal: `id: 1`)

---

## Urutan 2 — Buat Warehouse (WAJIB SEBELUM STOCK)
**POST** `http://localhost:8080/api/warehouses`
```json
// create_warehouse_request.json
{
    "code": "WH-JKT-01",
    "name": "Gudang Jakarta Pusat"
}
```
Catat `id` dari response (misal: `id: 1`)

Buat warehouse kedua untuk keperluan transfer:
```json
{
    "code": "WH-SBY-01",
    "name": "Gudang Surabaya"
}
```
Catat `id` dari response (misal: `id: 2`)

---

## Urutan 3 — Buat Product
**POST** `http://localhost:8080/api/products`
```json
// create_product_request.json
{
    "skuCode": "SKU-001",
    "name": "Laptop Asus",
    "price": 15000000.0,
    "categoryId": 1
}
```
Catat `id` dari response (misal: `id: 1`)

---

## Urutan 4 — Update Product
**PUT** `http://localhost:8080/api/products/1`
```json
// update_product_request.json
{
    "skuCode": "SKU-001",
    "name": "Laptop Asus Updated",
    "price": 16000000.0,
    "categoryId": 1
}
```

---

## Urutan 5 — Stock In (Masukkan Stok ke Gudang)
**POST** `http://localhost:8080/api/stock/in`
```json
// stock_in_request.json
{
    "productId": 1,
    "warehouseId": 1,
    "quantity": 50
}
```

---

## Urutan 6 — Transfer Stok Antar Gudang
**POST** `http://localhost:8080/api/stock/transfer`
```json
// transfer_request.json
{
    "sku_code": "SKU-001",
    "from_warehouse_id": 1,
    "to_warehouse_id": 2,
    "quantity": 10
}
```

---

## Urutan 7 — Cek Low Stock
**GET** `http://localhost:8080/api/products/low-stock`

---

## Urutan 8 — Cek Stock Summary per SKU
**GET** `http://localhost:8080/api/products/SKU-001/stock-summary`

---

## Urutan 9 — Soft Delete Product
**PUT** `http://localhost:8080/api/products/delete/1`

---

## Urutan 10 — Restore Product
**PUT** `http://localhost:8080/api/products/restore/1`
