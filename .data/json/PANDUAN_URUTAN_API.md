# Panduan Urutan Penggunaan API

Ikuti urutan ini agar tidak error karena dependency antar data.

---

## Urutan 1 — Buat Category (WAJIB PERTAMA)
**POST** `http://localhost:8080/api/categories`


Catat `id` dari response (misal: `id: 1`)

---

## Urutan 2 — Buat Warehouse (WAJIB SEBELUM STOCK)
**POST** `http://localhost:8080/api/warehouses`

Catat `id` dari response (misal: `id: 1`)

Buat warehouse kedua untuk keperluan transfer:

Catat `id` dari response (misal: `id: 2`)

---

## Urutan 3 — Buat Product
**POST** `http://localhost:8080/api/products`

Catat `id` dari response (misal: `id: 1`)

---

## Urutan 4 — Update Product
**PUT** `http://localhost:8080/api/products/1`

---

## Urutan 5 — Stock In (Masukkan Stok ke Gudang)
**POST** `http://localhost:8080/api/stock/in`

---

## Urutan 6 — Transfer Stok Antar Gudang
**POST** `http://localhost:8080/api/stock/transfer`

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

---

## Update Warehouse (Opsional)
**PUT** `http://localhost:8080/api/warehouses/1`
```json
// update_warehouse_request.json
{
    "code": "WH-JKT-01-UPD",
    "name": "Gudang Jakarta Pusat Updated"
}
```