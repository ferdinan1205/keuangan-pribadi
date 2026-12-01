package com.latihan.backend.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public abstract class Transaksi {
    private final String id;
    private final BigDecimal jumlah;
    private final String kategori;
    private final LocalDate tanggal;

    protected Transaksi(BigDecimal jumlah, String kategori, LocalDate tanggal) {
        if (jumlah == null || jumlah.signum() <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        }
        if (kategori == null || kategori.isBlank()) {
            throw new IllegalArgumentException("Kategori tidak boleh kosong");
        }
        this.id = UUID.randomUUID().toString();
        this.jumlah = jumlah;
        this.kategori = kategori;
        this.tanggal = tanggal != null ? tanggal : LocalDate.now();
    }

    public String getId() { return id; }
    public BigDecimal getJumlah() { return jumlah; }
    public String getKategori() { return kategori; }
    public LocalDate getTanggal() { return tanggal; }

    // Setiap subclass wajib menentukan dampaknya ke saldo
    public abstract BigDecimal pengaruhiSaldo(BigDecimal saldoSekarang);
}