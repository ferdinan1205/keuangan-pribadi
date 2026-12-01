# Keuangan Pribadi

Aplikasi pencatat keuangan pribadi dengan backend Spring Boot (OOP) dan frontend Next.js, dijalankan dengan Docker.

## Identitas

- Nama: Ferdinan Aditiya Sahputra
- NPM: 2371020131
- Kelas: 7D / Kelompok 9

## Tautan

- Repositori: https://github.com/ferdinan1205/keuangan-pribadi
- Video tutorial: [LINK VIDEO]

## Teknologi

- Backend: Java 21, Spring Boot 4.2.0
- Frontend: Next.js 16.4.6 (App Router)
- Container: Docker (Dockerfile multi-stage untuk backend dan frontend) dan Docker Compose

## Fitur

- Melihat saldo
- Mencatat pemasukan dan pengeluaran
- Validasi input dan penolakan pengeluaran yang melebihi saldo
- Ringkasan pengeluaran per bulan per kategori (endpoint backend)

## Struktur Proyek

```
keuangan-pribadi/
├── backend/            # Spring Boot (model OOP, service, controller, Dockerfile)
├── frontend/           # Next.js (halaman utama, Dockerfile)
└── docker-compose.yml
```

## Cara Menjalankan

Prasyarat: Docker Desktop.

```
docker compose up --build
```

Buka http://localhost:3000. Backend berjalan di http://localhost:8080.
Hentikan dengan Ctrl + C, lalu `docker compose down`.

## Endpoint Backend

| Method | Path | Keterangan |
|---|---|---|
| GET | /saldo | Saldo saat ini |
| POST | /transaksi | Tambah transaksi (tipe MASUK/KELUAR, jumlah, kategori, tanggal) |
| GET | /ringkasan/{bulan} | Ringkasan pengeluaran per kategori, format bulan `2026-12` |

## Catatan dan Batasan

- Data disimpan di memori, jadi hilang saat container dihentikan.
- URL backend (`http://localhost:8080`) ditulis langsung di frontend dan diakses dari browser.